package com.example.projeto_mobile.ui.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projeto_mobile.R
import com.example.projeto_mobile.model.Task
import com.example.projeto_mobile.ui.adapter.TaskAdapter

class HomeFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {

        Log.d("Lifecycle", "HomeFragment: onCreateView chamado")

        val view = inflater.inflate(R.layout.activity_home_fragment, container, false)

        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerTasks)

        val tasks = listOf(
            Task(1, "Estudar Kotlin", "Revisar conceitos de Fragments e Ciclo de Vida"),
            Task(2, "Projeto Android", "Finalizar a implementação da RecyclerView"),
            Task(3, "Gravar Vídeo", "Explicar o projeto para a entrega no YouTube")
        )

        //recycle
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = TaskAdapter(tasks)

        return view
    }

    override fun onResume() {
        super.onResume()
        Log.d("Lifecycle", "HomeFragment: onResume chamado")
    }
}