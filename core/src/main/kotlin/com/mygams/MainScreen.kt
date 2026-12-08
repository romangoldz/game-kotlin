package com.mygams

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import ktx.app.KtxScreen

class MainScreen(
    private val batch: SpriteBatch,
    private val font: BitmapFont
) : KtxScreen {

    private var counter = 0

    override fun render(delta: Float) {
        batch.begin()

        font.draw(
            batch,
            "Hello, LibKTX!",
            50f,
            Gdx.graphics.height - 50f
        )

        font.draw(
            batch,
            "FPS: ${Gdx.graphics.framesPerSecond}",
            50f,
            Gdx.graphics.height - 100f
        )

        font.draw(
            batch,
            "Clicks: $counter",
            50f,
            Gdx.graphics.height - 150f
        )

        batch.end()

        if (Gdx.input.justTouched()) {
            counter++
        }
    }
}