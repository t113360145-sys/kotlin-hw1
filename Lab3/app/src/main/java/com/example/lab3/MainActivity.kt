package com.example.lab3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lab3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // ViewBinding：取代 8 行 findViewById，元件型別在編譯時就確定
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 設定 btnMora 的點擊事件
        binding.btnMora.setOnClickListener { play() }
    }

    // 進行一次猜拳
    private fun play() {
        // trim() 去掉前後空白：原本只輸入空白鍵也能開始遊戲
        val playerName = binding.edName.text.toString().trim()
        if (playerName.isEmpty()) {
            binding.tvText.setText(R.string.msg_need_name)
            return
        }

        val myMora = selectedMora()      // 玩家出拳
        val targetMora = Mora.random()   // 電腦出拳

        // 顯示玩家姓名、我方出拳、電腦出拳
        binding.tvName.text = getString(R.string.result_name, playerName)
        binding.tvMyMora.text = getString(R.string.result_my_mora, getString(myMora.label))
        binding.tvTargetMora.text = getString(R.string.result_target_mora, getString(targetMora.label))

        // 判斷勝負：讀起來就是「平手／我贏過電腦／電腦贏」
        val (winner, message) = when {
            myMora == targetMora -> getString(R.string.draw) to R.string.msg_draw
            myMora.beats(targetMora) -> playerName to R.string.msg_win
            else -> getString(R.string.computer) to R.string.msg_lose
        }
        binding.tvWinner.text = getString(R.string.result_winner, winner)
        binding.tvText.setText(message)
    }

    // 依照 RadioGroup 選取的按鈕回傳玩家出的拳
    private fun selectedMora(): Mora = when (binding.radioGroup.checkedRadioButtonId) {
        R.id.btnScissor -> Mora.SCISSOR
        R.id.btnStone -> Mora.STONE
        else -> Mora.PAPER
    }
}
