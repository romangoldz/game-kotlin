package com.mygams
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator
import com.badlogic.gdx.scenes.scene2d.ui.Skin
import com.badlogic.gdx.scenes.scene2d.ui.TextButton

class General : ScreenAdapter() {

    private lateinit var skin: Skin
    private lateinit var stage: Stage

    override fun show() {
        stage = Stage(ScreenViewport())

        // Завантажуємо Skin
        skin = Skin(Gdx.files.internal("ui/uiskin.json"))

        // Генеруємо шрифт
        val generator = FreeTypeFontGenerator(
            Gdx.files.internal("fonts/font_1.ttf")
        )

        val parameter = FreeTypeFontGenerator.FreeTypeFontParameter()
        parameter.size = 32
        parameter.color = Color.WHITE

        val font = generator.generateFont(parameter)
        generator.dispose()

        // Додаємо шрифт до Skin
        skin.add("my-font", font)

        // Створюємо стиль кнопки
        val buttonStyle = TextButton.TextButtonStyle(
            skin.get("default", TextButton.TextButtonStyle::class.java)
        )

        buttonStyle.font = skin.getFont("my-font")

        // Створюємо кнопку
        val button = TextButton("START GAME", buttonStyle)

        button.setSize(250f, 70f)
        button.setPosition(100f, 100f)

        stage.addActor(button)

        Gdx.input.inputProcessor = stage
    }

    override fun render(delta: Float) {
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f)

        stage.act(delta)
        stage.draw()
    }

    override fun dispose() {
        stage.dispose()
        skin.dispose()
    }
}