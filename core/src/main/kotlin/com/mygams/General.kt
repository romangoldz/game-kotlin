package com.mygams

import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import ktx.app.KtxGame
import ktx.app.KtxScreen

class General : KtxGame<KtxScreen>() {

    private val batch by lazy { SpriteBatch() }
    private val font by lazy { BitmapFont() }

    override fun create() {
        addScreen(MainScreen(batch, font))
        setScreen<MainScreen>()

        super.create()
    }

    override fun dispose() {
        batch.dispose()
        font.dispose()

        super.dispose()
    }
}