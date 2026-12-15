package com.example.lab3

import androidx.annotation.StringRes

// 用 enum 表示三種拳，取代原本的 0、1、2：
// 程式裡直接寫 Mora.SCISSOR，不必記「0 代表剪刀」
enum class Mora(@StringRes val label: Int) {
    SCISSOR(R.string.scissor),
    STONE(R.string.stone),
    PAPER(R.string.paper);

    // 這個拳能贏過哪一個拳
    private val beatsMora: Mora
        get() = when (this) {
            SCISSOR -> PAPER   // 剪刀贏布
            STONE -> SCISSOR   // 石頭贏剪刀
            PAPER -> STONE     // 布贏石頭
        }

    // 判斷是否贏過對手，取代原本三組 && 與 || 的條件
    fun beats(other: Mora): Boolean = beatsMora == other

    companion object {
        // 電腦隨機出拳
        fun random(): Mora = entries.random()
    }
}
