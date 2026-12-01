package com.mygams

import com.badlogic.gdx.ApplicationAdapter
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.g2d.Animation
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.g2d.TextureAtlas
import com.badlogic.gdx.graphics.g2d.TextureRegion

class General : ApplicationAdapter() {
    private lateinit var batch: SpriteBatch
    private lateinit var atlas: TextureAtlas
    private var stateTime: Float? = null
    lateinit var walkAnim: Animation<TextureRegion>
    private lateinit var currectFrame: TextureRegion
    
    
    override fun create() {
        batch = SpriteBatch()
        atlas = TextureAtlas("player/atlas.atlas")

        walkAnim = Animation(0.05f, atlas.findRegions("player_run_right"), Animation.PlayMode.LOOP)
        
        stateTime = 0f
    }
    
    override fun render(delta: Float) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)
        
        stateTime += delta
        currectFrame = walkAnim.getKeyFrame(stateTime, true)
        batch.begin()
        batch.draw(currectFrame, 100f, 100f)
        batch.end()
    }
    
    override fun dispose() {
        batch.dispose()
        atlas.dispose()
    }
    
}