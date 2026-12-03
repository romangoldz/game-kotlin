package com.mygams

import com.badlogic.gdx.ApplicationAdapter
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator

class general : ApplicationAdapter() {

    private lateinit var batch: SpriteBatch
    private lateinit var font: BitmapFont
    private lateinit var generator: FreeTypeFontGenerator

    override fun create() {
        batch = SpriteBatch()

        // Завантажуємо власний TTF шрифт
        generator = FreeTypeFontGenerator(
            Gdx.files.internal("fonts/font_1.ttf")
        )

        // Налаштування шрифту
        val parameter = FreeTypeFontGenerator.FreeTypeFontParameter()

        parameter.size = 32
        parameter.color = Color.WHITE

        // Підтримка української кирилиці
        parameter.characters =
            FreeTypeFontGenerator.DEFAULT_CHARS + "іїєґІЇЄҐ"

        // Згладжування
        parameter.minFilter = Texture.TextureFilter.Linear
        parameter.magFilter = Texture.TextureFilter.Linear

        // Генеруємо BitmapFont
        font = generator.generateFont(parameter)

        // Генератор більше не потрібен
        generator.dispose()
    }

    override fun render() {
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.15f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)

        batch.begin()

        font.draw(
            batch,
            "Привіт, Україно!",
            100f,
            300f
        )

        font.draw(
            batch,
            "Це мій власний шрифт у LibGDX",
            100f,
            250f
        )

        batch.end()
    }

    override fun dispose() {
        font.dispose()
        batch.dispose()
    }
}
