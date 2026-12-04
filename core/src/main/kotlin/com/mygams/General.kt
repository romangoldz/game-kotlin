package com.mygams
import com.badlogic.gdx.ApplicationListener
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator
import com.badlogic.gdx.scenes.scene2d.Stage
import com.badlogic.gdx.scenes.scene2d.ui.TextButton
import com.badlogic.gdx.scenes.scene2d.utils.Drawable
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable
import com.badlogic.gdx.graphics.Pixmap
import com.badlogic.gdx.graphics.g2d.TextureRegion

class General : ApplicationListener {

    private lateinit var stage: Stage
    private lateinit var font: BitmapFont
    private lateinit var button: TextButton

    override fun create() {
        stage = Stage()

        // Генеруємо шрифт
        val generator = FreeTypeFontGenerator(
            Gdx.files.internal("fonts/font_1.ttf")
        )

        val parameter =
            FreeTypeFontGenerator.FreeTypeFontParameter().apply {
                size = 32
                color = Color.WHITE
                characters =
                    FreeTypeFontGenerator.DEFAULT_CHARS +
                    "абвгґдеєжзиіїйклмнопрстуфхцчшщьюя" +
                    "АБВГҐДЕЄЖЗИІЇЙКЛМНОПРСТУФХЦЧШЩЬЮЯ"
            }

        font = generator.generateFont(parameter)
        generator.dispose()

        // Створюємо стиль кнопки
        val style = TextButton.TextButtonStyle().apply {
            this.font = font
            fontColor = Color.WHITE
        }

        // Створюємо кнопку
        button = TextButton("Почати гру", style)

        button.setSize(250f, 70f)
        button.setPosition(100f, 200f)

        stage.addActor(button)

        Gdx.input.inputProcessor = stage
    }

    override fun render() {
        stage.act(Gdx.graphics.deltaTime)
        stage.draw()
    }

    override fun dispose() {
        stage.dispose()
        font.dispose()
    }

    override fun resize(width: Int, height: Int) {
        TODO("Not yet implemented")
    }

    override fun pause() {
        TODO("Not yet implemented")
    }

    override fun resume() {
        TODO("Not yet implemented")
    }
}
