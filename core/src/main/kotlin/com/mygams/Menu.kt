package com.mygams

import com.badlogic.gdx.Game
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Screen
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator
import com.badlogic.gdx.scenes.scene2d.InputEvent
import com.badlogic.gdx.scenes.scene2d.Stage
import com.badlogic.gdx.scenes.scene2d.ui.Skin
import com.badlogic.gdx.scenes.scene2d.ui.TextButton
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.utils.viewport.ScreenViewport

class Menu(var game: Game) : Screen {

    private val stage = Stage(ScreenViewport())
    private val skin = Skin(Gdx.files.internal("ui/uiskin.json"))

    // Генеруємо шрифт один раз у конструкторі (або в show(), якщо хочеш ліниво)
    private val font: BitmapFont = generateFont()
    private val smallFont: BitmapFont = generateFont(size = 20)

    init {
        // Створюємо стиль на основі кастомного шрифту
        val buttonStyle = TextButton.TextButtonStyle().apply {
            font = this@Menu.font
            fontColor = Color.BLACK
            downFontColor = Color.DARK_GRAY
            overFontColor = Color.WHITE
            // якщо хочеш фон кнопки зі скіна — можна взяти:
            // up = skin.getDrawable("default-round")
            // down = skin.getDrawable("default-round-down")
        }

        val newGameButton = TextButton("New game", buttonStyle).apply {
            setSize(1300f, 180f)
            setPosition(175f, 400f)
            addListener(object : ClickListener() {
                override fun clicked(event: InputEvent, x: Float, y: Float) {
                    // НЕ викликаємо dispose() тут — LibGDX сам викличе hide()
                    game.screen = TileMap(game)
                }
            })
        }
        stage.addActor(newGameButton)

        val settingsButton = TextButton("Settings", buttonStyle).apply {
            setSize(1300f, 180f)
            setPosition(175f, 150f)
            addListener(object : ClickListener() {
                override fun clicked(event: InputEvent, x: Float, y: Float) {
                    game.screen = UI(game)
                }
            })
        }
        stage.addActor(settingsButton)
    }

    /** Генерує BitmapFont з TTF-файлу. */
    private fun generateFont(size: Int = 32): BitmapFont {
        val generator = FreeTypeFontGenerator(Gdx.files.internal("fonts/font_1.ttf"))
        val parameter = FreeTypeFontGenerator.FreeTypeFontParameter().apply {
            this.size = size
            this.color = Color.BLACK
            this.minFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear
            this.magFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear
            // Якщо потрібна кирилиця — обов'язково вкажи символи:
            // this.characters = FreeTypeFontGenerator.DEFAULT_CHARS +
            //     "АБВГҐДЕЄЖЗИІЇЙКЛМНОПРСТУФХЦЧШЩЬЮЯ" +
            //     "абвгґдеєжзиіїйклмнопрстуфхцчшщьюя"
        }
        val generated = generator.generateFont(parameter)
        generator.dispose()
        return generated
    }

    override fun show() {
        Gdx.input.inputProcessor = stage
    }

    override fun hide() {
        if (Gdx.input.inputProcessor === stage) {
            Gdx.input.inputProcessor = null
        }
    }

    override fun render(delta: Float) {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f)
        stage.act(delta)
        stage.draw()
    }

    override fun resize(width: Int, height: Int) {
        stage.viewport.update(width, height, true)
    }

    override fun pause() {}
    override fun resume() {}

    override fun dispose() {
        stage.dispose()
        skin.dispose()
        font.dispose()
        smallFont.dispose()
    }
}