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

class MainScreen : ScreenAdapter() {

    private lateinit var skin: Skin
    private lateinit var stage: Stage

    override fun show() {
        stage = Stage(ScreenViewport())

        skin = Skin()

        // Генеруємо шрифт
        val generator = FreeTypeFontGenerator(
            Gdx.files.internal("fonts/font_1.ttf")
        )

        val parameter = FreeTypeFontGenerator.FreeTypeFontParameter()
        parameter.size = 32
        parameter.color = Color.WHITE

        val font = generator.generateFont(parameter)
        generator.dispose()

        skin.add("my-font", font)

        // Стиль кнопки
        val buttonStyle = TextButton.TextButtonStyle()
        buttonStyle.font = skin.getFont("my-font")
        buttonStyle.fontColor = Color.WHITE

        skin.add("main-button", buttonStyle)

        // Кнопка
        val button = TextButton("PLAY GAME", skin, "main-button")

        button.setSize(250f, 70f)
        button.setPosition(
            Gdx.graphics.width / 2f - 125f,
            Gdx.graphics.height / 2f - 35f
        )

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