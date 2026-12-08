package com.mygams

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator
import com.badlogic.gdx.scenes.scene2d.Stage
import com.badlogic.gdx.scenes.scene2d.ui.Skin
import com.badlogic.gdx.scenes.scene2d.ui.TextButton
import com.badlogic.gdx.utils.viewport.ScreenViewport
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeSkin

class MainScreen : ScreenAdapter() {

    private lateinit var skin: Skin
    private lateinit var stage: Stage
    private lateinit var button: TextButton

    override fun show() {
        stage = Stage(ScreenViewport())

        skin = FreeTypeSkin(Gdx.files.internal("fonts/skin.json"))

        button = TextButton("Жми блять", skin)
        button.setSize(200f, 60,)
        button.setPosition(400f, 200f)
        
        
        stage.addActor(button)

        Gdx.input.inputProcessor = stage
    }

    override fun render(delta: Float) {
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f)

        stage.act(delta)
        stage.draw()
    }

    override fun resize(width: Int, height: Int) {
        stage.viewport.update(width, height, true)
    }

    override fun dispose() {
        stage.dispose()
        skin.dispose()
    }
}