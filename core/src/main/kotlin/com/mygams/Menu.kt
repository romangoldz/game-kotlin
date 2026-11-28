package com.mygams

import com.badlogic.gdx.Game
import com.badlogic.gdx.Screen
import com.badlogic.gdx.scenes.scene2d.Stage
import com.badlogic.gdx.scenes.scene2d.ui.Skin
import com.badlogic.gdx.scenes.scene2d.ui.TextButton
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.scenes.scene2d.InputEvent
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator


class Menu(var game: Game) : Screen {
    private val stage = Stage()
    private val skin = Skin(Gdx.files.internal("ui/uiskin.json"))
    private var font = BitmapFont()
    

    init {
        val button = TextButton("New game", skin).apply {
            setSize(1300f, 180f)
            setPosition(175f, 400f)
            label.setFontScale(3f)
            addListener(object : ClickListener() {
                override fun clicked(event: InputEvent, x: Float, y: Float) {
                    val next = TileMap(game)
                    dispose()
                    game.screen = next
                }
            })
        }
        stage.addActor(button)
    }
    
    init {
        val button2 = TextButton("Settings", skin).apply {
            setSize(1300f, 180f)
            setPosition(175f, 150f)
            label.setFontScale(3f)
            addListener(object : ClickListener() {
                override fun clicked(event: InputEvent, x: Float, y: Float) {
                    val next: UI = UI(game)
                    dispose()
                    game.screen = next
                }
            })
        }
        stage.addActor(button2)
    }

    override fun show() {
        Gdx.input.inputProcessor = stage
        val generator = FreeTypeFontGenerator(Gdx.files.internal("fonts/font_1.ttf"))
        
        val parameter = FreeTypeFontGenerator.FreeTypeFontParameter()
        parameter.size = 32
        parameter.color = Color.BLACK
        
        font = generator.generateFont(parameter)
        generator.dispose()
        
        val style = TextButton.TextButtonStyle()
        style.font = font
        style.fontColor = Color.BLACK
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
    }
}