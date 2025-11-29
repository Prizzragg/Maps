package ru.netology.nmedia.ui.ui

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import ru.netology.nmedia.R
import ru.netology.nmedia.ui.dto.Marker
import ru.netology.nmedia.ui.viewmodel.MarkerViewModel

class AddPlaceDialog : DialogFragment() {

    companion object {
        private const val ID_KEY = "ID_KEY"
        private const val LAT_KEY = "LAT_KEY"
        private const val LONG_KEY = "LONG_KEY"
        fun newInstance(latitude: Double, longitude: Double, id: Int? = null) =
            AddPlaceDialog().apply {
                arguments = bundleOf(LAT_KEY to latitude, LONG_KEY to longitude, ID_KEY to id)
            }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val viewModel by activityViewModels<MarkerViewModel>()
        val view = AppCompatEditText(requireContext())
        return AlertDialog.Builder(requireContext())
            .setView(view)
            .setTitle(getString(R.string.enter_text))
            .setPositiveButton(android.R.string.ok) { _, _ ->
                val text = view.text?.toString()?.takeIf { it.isNotBlank() } ?: run {
                    Toast.makeText(requireContext(), R.string.empty, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                viewModel.insertMarkers(
                    Marker(
                        id = requireArguments().getSerializable(ID_KEY) as? Int ?: 0,
                        latitude = requireArguments().getDouble(LAT_KEY),
                        longitude = requireArguments().getDouble(LONG_KEY),
                        text = text,
                    )
                )
            }
            .create()
    }
}