package si.uni_lj.fri.pbd.architecturelab.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import si.uni_lj.fri.pbd.architecturelab.MainViewModel
import si.uni_lj.fri.pbd.architecturelab.MainViewModelFactory
import si.uni_lj.fri.pbd.architecturelab.Product
import si.uni_lj.fri.pbd.architecturelab.ProductRepository
import si.uni_lj.fri.pbd.architecturelab.R
import si.uni_lj.fri.pbd.architecturelab.databinding.FragmentMainBinding

class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private lateinit var mViewModel: MainViewModel
    private lateinit var adapter: ProductListAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //TODO: Instantiate repository and factory, and set mViewModel


        listenerSetup()
        observerSetup()
        recyclerSetup()
    }

    private fun listenerSetup() {
        val addButton = binding.addButton
        val findButton = binding.findButton
        val deleteButton = binding.deleteButton

        addButton.setOnClickListener {
            val quantityInt = binding.productQuantity.text.toString().toIntOrNull()

            if (binding.productName.text.isNotBlank() && quantityInt != null) {
                val product = Product()
                product.name = binding.productName.text.toString()
                product.quantity = quantityInt
                mViewModel.insertProduct(product)
                clearFields()
            } else {
                binding.productID.text = "Incomplete information"
            }
        }
        findButton.setOnClickListener {
            // TODO: call mViewModel.findProduct with the name a user set in productName


        }
        deleteButton.setOnClickListener {
            // TODO: call mViewModel.deleteProducts with the name a user set in productName and then call clearFields()

        }
    }

    private fun observerSetup() {

        // TODO: set observer for mViewModel.allProducts


        // TODO: set observer for mViewModel.searchResults

    }

    private fun recyclerSetup() {
        adapter = ProductListAdapter(R.layout.product_list_item)
        val recyclerView: RecyclerView = binding.productRecycler
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter
    }

    private fun clearFields() {
        binding.productID.text = ""
        binding.productName.setText("")
        binding.productQuantity.setText("")
    }
}
