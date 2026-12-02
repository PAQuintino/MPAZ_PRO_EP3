
package cl.mpazpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.mpazpro.network.RetrofitProvider
import cl.mpazpro.network.UserRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class UserRole {
    STUDENT,
    TEACHER,
    UTP
}

data class AccessState(
    val name: String = "",
    val role: UserRole = UserRole.STUDENT,
    val error: String? = null,
    val userId: Long? = null,
    val isRegistering: Boolean = false,
    val successMessage: String? = null
)

class AccessViewModel : ViewModel() {

    private val _state = MutableStateFlow(AccessState())
    val state: StateFlow<AccessState> = _state.asStateFlow()

    fun updateName(value: String) {
        val clean = value.trim()

        val validationMessage = when {
            clean.isEmpty() -> null
            clean.length < 3 ->
                "El nombre debe tener al menos 3 caracteres."
            else -> null
        }

        _state.value = _state.value.copy(
            name = value,
            error = validationMessage,
            successMessage = null
        )
    }

    fun updateRole(role: UserRole) {
        _state.value = _state.value.copy(
            role = role,
            error = null,
            successMessage = null
        )
    }

    fun validate(): Boolean {
        val clean = _state.value.name.trim()

        if (clean.length < 3) {
            _state.value = _state.value.copy(
                error = "Escribe un nombre de al menos 3 caracteres."
            )
            return false
        }

        _state.value = _state.value.copy(
            name = clean,
            error = null
        )

        return true
    }

    fun registerUser(onSuccess: () -> Unit) {

        if (!validate()) return

        val currentState = _state.value

        if (currentState.isRegistering) return

        val roleName = when (currentState.role) {
            UserRole.STUDENT -> "ESTUDIANTE"
            UserRole.TEACHER -> "DOCENTE"
            UserRole.UTP -> "UTP"
        }

        val request = UserRequest(
            name = currentState.name.trim(),
            role = roleName
        )

        viewModelScope.launch {

            _state.value = _state.value.copy(
                isRegistering = true,
                error = null,
                successMessage = null
            )

            try {
                val response = withContext(Dispatchers.IO) {
                    RetrofitProvider.users.createUser(request)
                }

                if (response.isSuccessful) {

                    val user = response.body()

                    if (user != null) {
                        _state.value = _state.value.copy(
                            userId = user.id,
                            name = user.name,
                            isRegistering = false,
                            error = null,
                            successMessage = "Usuario registrado correctamente."
                        )

                        onSuccess()

                    } else {
                        _state.value = _state.value.copy(
                            isRegistering = false,
                            error = "El servidor no devolvió los datos del usuario."
                        )
                    }

                } else {
                    _state.value = _state.value.copy(
                        isRegistering = false,
                        error = "Error al registrar el usuario. Código HTTP: ${response.code()}"
                    )
                }

            } catch (exception: Exception) {

                _state.value = _state.value.copy(
                    isRegistering = false,
                    error = "No se pudo conectar con Users Service: ${
                        exception.localizedMessage ?: "Error desconocido"
                    }"
                )
            }
        }
    }
}
