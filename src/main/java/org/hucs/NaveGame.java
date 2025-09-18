package org.hucs;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import java.util.Random;

public class NaveGame extends ApplicationAdapter {


    private ShapeRenderer shape;

    // Nave
    private float naveX, naveY;
    private final float naveSize = 40;
    private final float velocidade = 200;

    // Estrelas (parallax)
    private static final int NUM_ESTRELAS = 100;
    private float[] estrelasX = new float[NUM_ESTRELAS];
    private float[] estrelasY = new float[NUM_ESTRELAS];
    private float[] estrelasVel = new float[NUM_ESTRELAS];
    private Random random = new Random();

    @Override
    public void create() {
        shape = new ShapeRenderer();

        naveX = Gdx.graphics.getWidth() / 2f - naveSize / 2f;
        naveY = 100;

        // Inicializa estrelas
        for (int i = 0; i < NUM_ESTRELAS; i++) {
            estrelasX[i] = random.nextInt(Gdx.graphics.getWidth());
            estrelasY[i] = random.nextInt(Gdx.graphics.getHeight());
            estrelasVel[i] = 50 + random.nextFloat() * 150; // velocidades diferentes
        }
    }

    @Override
    public void render() {
        // Limpa tela (preto)
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        float delta = Gdx.graphics.getDeltaTime();

        // Movimento da nave
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) naveX -= velocidade * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) naveX += velocidade * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) naveY += velocidade * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) naveY -= velocidade * delta;

        // Limites da tela
        naveX = Math.max(0, Math.min(naveX, Gdx.graphics.getWidth() - naveSize));
        naveY = Math.max(0, Math.min(naveY, Gdx.graphics.getHeight() - naveSize));

        // Atualiza estrelas
        for (int i = 0; i < NUM_ESTRELAS; i++) {
            estrelasY[i] -= estrelasVel[i] * delta;
            if (estrelasY[i] < 0) {
                estrelasY[i] = Gdx.graphics.getHeight();
                estrelasX[i] = random.nextInt(Gdx.graphics.getWidth());
            }
        }

        // Desenha
        shape.begin(ShapeRenderer.ShapeType.Filled);

        // Estrelas
        shape.setColor(Color.WHITE);
        for (int i = 0; i < NUM_ESTRELAS; i++) {
            shape.circle(estrelasX[i], estrelasY[i], 2);
        }

        // Nave
        shape.setColor(Color.CYAN);
        shape.rect(naveX, naveY, naveSize, naveSize);

        shape.end();
    }

    @Override
    public void dispose() {
        shape.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Nave no Espaço");
        config.setWindowedMode(800, 600);
        config.useVsync(true);
        new Lwjgl3Application(new NaveGame(), config);
    }
}
