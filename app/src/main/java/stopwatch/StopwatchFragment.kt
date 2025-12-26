package com.example.clock.stopwatch
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.clock.R

class StopwatchFragment : Fragment() {

    private lateinit var tvTime: TextView
    private lateinit var btnStart: Button
    private lateinit var btnReset: Button

    private var handler = Handler(Looper.getMainLooper())
    private var startTime = 0L
    private var timeInMilliseconds = 0L
    private var timeSwapBuff = 0L
    private var updateTime = 0L

    private var isRunning = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_stopwatch, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvTime = view.findViewById(R.id.tvStopwatchTime)
        btnStart = view.findViewById(R.id.btnStart)
        btnReset = view.findViewById(R.id.btnReset)

        btnStart.setOnClickListener {
            if (!isRunning) {
                // START / RESUME
                startTime = SystemClock.uptimeMillis()
                handler.postDelayed(updateTimerThread, 0)
                isRunning = true
                btnStart.text = "Pause"
            } else {
                // PAUSE
                timeSwapBuff += timeInMilliseconds
                handler.removeCallbacks(updateTimerThread)
                isRunning = false
                btnStart.text = "Start"
            }
        }

        btnReset.setOnClickListener {
            startTime = 0L
            timeInMilliseconds = 0L
            timeSwapBuff = 0L
            updateTime = 0L
            isRunning = false
            handler.removeCallbacks(updateTimerThread)
            tvTime.text = "00:00:000"
            btnStart.text = "Start"
        }
    }

    private val updateTimerThread: Runnable = object : Runnable {
        override fun run() {
            timeInMilliseconds = SystemClock.uptimeMillis() - startTime
            updateTime = timeSwapBuff + timeInMilliseconds

            val secs = (updateTime / 1000).toInt()
            val mins = secs / 60
            val milliseconds = (updateTime % 1000).toInt()

            val seconds = secs % 60

            // Update the UI
            tvTime.text = String.format("%02d:%02d:%03d", mins, seconds, milliseconds)

            // Loop the thread every 10 milliseconds for smooth display
            handler.postDelayed(this, 10)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Stop the handler to prevent memory leaks when the user leaves the fragment
        handler.removeCallbacks(updateTimerThread)
    }
}