package com.mygams
import com.badlogic.gdx.ApplicationAdapter
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.PerspectiveCamera
import com.badlogic.gdx.graphics.g3d.Environment
import com.badlogic.gdx.graphics.g3d.Model
import com.badlogic.gdx.graphics.g3d.ModelBatch
import com.badlogic.gdx.graphics.g3d.ModelInstance
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight
import com.badlogic.gdx.graphics.g3d.loader.G3dModelLoader
import com.badlogic.gdx.utils.UBJsonReader

class Simple3DApp : ApplicationAdapter() {
    
    private lateinit var camera: PerspectiveCamera
    private lateinit var modelBatch: ModelBatch
    private lateinit var model: Model
    private lateinit var instance: ModelInstance
    private lateinit var environment: Environment

    override fun create() {
        // 1. Создаем батч для отрисовки 3Д моделей
        modelBatch = ModelBatch()

        // 2. Настраиваем камеру (угол обзора, ширина, высота, ближняя и дальняя цирклинг-зоны)
        camera = PerspectiveCamera(67f, Gdx.graphics.width.toFloat(), Gdx.graphics.height.toFloat())
        camera.position.set(10f, 10f, 10f) // Где стоит камера
        camera.lookAt(0f, 0f, 0f)          // Куда смотрит (в центр)
        camera.near = 1f
        camera.far = 300f
        camera.update()

        // 3. Настраиваем свет (без него модель будет просто черным силуэтом)
        environment = Environment().apply {
            add(ColorAttribute(ColorAttribute.AmbientLight, 0.4f, 0.4f, 0.4f, 1f))
            add(DirectionalLight().set(0.8f, 0.8f, 0.8f, -1f, -0.8f, -0.2f))
        }

        // 4. Загружаем модель (например, куб или челик, конвертированный в .g3db)
        // Файл должен лежать в папке assets
        val loader = G3dModelLoader(UBJsonReader())
        model = loader.load(Gdx.files.internal("model.g3db"))
        instance = ModelInstance(model)
    }

    override fun render() {
        // Очищаем экран (цвет фона и буфер глубины — ОБЯЗАТЕЛЬНО для 3Д!)
        Gdx.gl.glViewport(0, 0, Gdx.graphics.width, Gdx.graphics.height)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT or GL20.GL_DEPTH_BUFFER_BIT)

        // Вращаем модельку каждый кадр для красоты
        instance.transform.rotate(0f, 1f, 0f, Gdx.graphics.deltaTime * 30f)

        // Рендерим модель
        modelBatch.begin(camera)
        modelBatch.render(instance, environment)
        modelBatch.end()
    }

    override fun dispose() {
        // Не забываем чистить за собой память, в нативной памяти GC не поможет!
        modelBatch.dispose()
        model.dispose()
    }
}