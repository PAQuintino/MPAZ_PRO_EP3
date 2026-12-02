package cl.mpazpro

import cl.mpazpro.viewmodel.AccessViewModel
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AccessViewModelTest {
    @Test
    fun rejectsNamesShorterThanThreeCharacters() {
        val viewModel = AccessViewModel()
        viewModel.updateName("Al")
        assertFalse(viewModel.validate())
    }

    @Test
    fun acceptsNamesWithAtLeastThreeCharacters() {
        val viewModel = AccessViewModel()
        viewModel.updateName("Ana")
        assertTrue(viewModel.validate())
    }
}
