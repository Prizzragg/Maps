package ru.netology.nmedia.ui.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.coroutineScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.flow.collectLatest
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.MarkersFragmentBinding
import ru.netology.nmedia.ui.adapter.MarkerAdapter
import ru.netology.nmedia.ui.dto.Marker
import ru.netology.nmedia.ui.viewmodel.MarkerViewModel

class MarkersFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = MarkersFragmentBinding.inflate(inflater, container, false)

        val viewModel by activityViewModels<MarkerViewModel>()

        val adapter = MarkerAdapter(object : MarkerAdapter.Listener {

            override fun onClick(marker: Marker) {
                findNavController().navigate(
                    R.id.action_markersFragment_to_fragmentMaps, bundleOf(
                        MapFragment.LAT_KEY to marker.latitude,
                        MapFragment.LONG_KEY to marker.longitude
                    )
                )
            }

            override fun onDelete(marker: Marker) {
                viewModel.deleteMarkerById(marker.id)
            }

            override fun onEdit(marker: Marker) {
                AddPlaceDialog.newInstance(
                    latitude = marker.latitude,
                    longitude = marker.longitude,
                    id = marker.id
                )
                    .show(childFragmentManager, null)
            }
        })

        binding.list.adapter = adapter

        viewLifecycleOwner.lifecycle.coroutineScope.launchWhenStarted {
            viewModel.markers.collectLatest { markers ->
                adapter.submitList(markers)
                binding.empty.isVisible = markers.isEmpty()
            }
        }

        return binding.root
    }
}