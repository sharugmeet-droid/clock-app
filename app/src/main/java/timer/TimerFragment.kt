package com.example.clock.timer
import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.clock.R

class TimerFragment : Fragment() {

    private lateinit var tvCountdown: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var etMinutes: EditText
    private lateinit var btnStartTimer: Button
    private lateinit var btnResetTimer: Button

    private var countDownTimer: CountDownTimer? = null
    private var isTimerRunning = false
    private var timeLeftInMillis: Long = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_timer, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvCountdown = view.findViewById(R.id.tvTimerCountdown)
        progressBar = view.findViewById(R.id.timerProgressBar)
        etMinutes = view.findViewById(R.id.etMinutesInput)
        btnStartTimer = view.findViewById(R.id.btnStartTimer)
        btnResetTimer = view.findViewById(R.id.btnResetTimer)

        btnStartTimer.setOnClickListener {
            if (isTimerRunning) {
                pauseTimer()
            } else {
                val input = etMinutes.text.toString()
                if (input.isEmpty()) {
                    Toast.makeText(context, "Please enter minutes", Toast.LENGTH_SHORT).show()
                } else {
                    // Start timer for the first time or resume
                    if (timeLeftInMillis == 0L) {
                        timeLeftInMillis = input.toLong() * 60000
                    }
                    startTimer(timeLeftInMillis)
                }
            }
        }

        btnResetTimer.setOnClickListener {
            resetTimer()
        }
    }

    private fun startTimer(duration: Long) {
        // Set progress bar max based on initial duration
        progressBar.max = (duration / 1000).toInt()

        countDownTimer = object : CountDownTimer(duration, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateCountDownText()
            }

            override fun onFinish() {
                isTimerRunning = false
                btnStartTimer.text = "Start"
                tvCountdown.text = "00:00"
                progressBar.progress = 0
                Toast.makeText(context, "Timer Finished!", Toast.LENGTH_LONG).show()
            }
        }.start()

        isTimerRunning = true
        btnStartTimer.text = "Pause"
    }

    private fun pauseTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
        btnStartTimer.text = "Resume"
    }

    private fun resetTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
        timeLeftInMillis = 0
        updateCountDownText()
        tvCountdown.text = "00:00"
        progressBar.progress = 0
        btnStartTimer.text = "Start"
        etMinutes.setText("")
    }

    private fun updateCountDownText() {
        val minutes = (timeLeftInMillis / 1000) / 60
        val seconds = (timeLeftInMillis / 1000) % 60
        val timeFormatted = String.format("%02d:%02d", minutes, seconds)

        tvCountdown.text = timeFormatted
        progressBar.progress = (timeLeftInMillis / 1000).toInt()
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel() // Stop the timer if fragment is destroyed
    }
}