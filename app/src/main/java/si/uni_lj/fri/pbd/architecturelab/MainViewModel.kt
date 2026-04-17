package si.uni_lj.fri.pbd.architecturelab

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel(private val repository: ProductRepository) : ViewModel() {

    // TODO: add LiveData field for allProducts

    // TODO: add encapsulated LiveData for searchResults

    // TODO: add functions for inserting, deleting, and finding a product

}