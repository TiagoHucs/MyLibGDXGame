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

public class NaveGame2 extends ApplicationAdapter {

    private ShapeRenderer shape;

    // Nave (sempre no centro)
    private float naveX, naveY;
    private final float naveSize = 40;

    private float angulo = 90; // começa apontada para cima (graus)
    private float velX = 0, velY = 0;
    private final float aceleracao = 200;
    private final float rotacaoVel = 180; // graus por segundo
    private final float atrito = 0.99f; // atrito espacial leve

    // Estrelas
    private static final int NUM_ESTRELAS = 200;
    private float[] estrelasX = new float[NUM_ESTRELAS];
    private float[] estrelasY = new float[NUM_ESTRELAS];
    private Random random = new Random();

    @Override
    public void create() {
        shape = new ShapeRenderer();

        naveX = Gdx.graphics.getWidth() / 2f;
        naveY = Gdx.graphics.getHeight() / 2f;

        // Inicializa estrelas
        for (int i = 0; i < NUM_ESTRELAS; i++) {
            estrelasX[i] = random.nextInt(Gdx.graphics.getWidth());
            estrelasY[i] = random.nextInt(Gdx.graphics.getHeight());
        }
    }

    @Override
    public void render() {
        // Limpa tela
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        float delta = Gdx.graphics.getDeltaTime();

        // Rotação da nave
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            angulo += rotacaoVel * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            angulo -= rotacaoVel * delta;
        }

        // Aceleração
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            float rad = (float) Math.toRadians(angulo);
            velX += Math.cos(rad) * aceleracao * delta;
            velY += Math.sin(rad) * aceleracao * delta;
        }

        // Atrito (diminui levemente a velocidade com o tempo)
        velX *= atrito;
        velY *= atrito;

        // Movimento das estrelas inverso ao da nave
        for (int i = 0; i < NUM_ESTRELAS; i++) {
            estrelasX[i] -= velX * delta;
            estrelasY[i] -= velY * delta;

            // Reposiciona estrela se sair da tela
            if (estrelasX[i] < 0) estrelasX[i] += Gdx.graphics.getWidth();
            if (estrelasX[i] > Gdx.graphics.getWidth()) estrelasX[i] -= Gdx.graphics.getWidth();
            if (estrelasY[i] < 0) estrelasY[i] += Gdx.graphics.getHeight();
            if (estrelasY[i] > Gdx.graphics.getHeight()) estrelasY[i] -= Gdx.graphics.getHeight();
        }

        // Desenho
        shape.begin(ShapeRenderer.ShapeType.Filled);

        // Estrelas
        shape.setColor(Color.WHITE);
        for (int i = 0; i < NUM_ESTRELAS; i++) {
            shape.circle(estrelasX[i], estrelasY[i], 2);
        }

        // Nave (triângulo apontando na direção)
        shape.setColor(Color.CYAN);

        float rad = (float) Math.toRadians(angulo);
        float frenteX = naveX + (float) Math.cos(rad) * naveSize;
        float frenteY = naveY + (float) Math.sin(rad) * naveSize;

        float lado1X = naveX + (float) Math.cos(rad + Math.toRadians(140)) * naveSize * 0.6f;
        float lado1Y = naveY + (float) Math.sin(rad + Math.toRadians(140)) * naveSize * 0.6f;

        float lado2X = naveX + (float) Math.cos(rad - Math.toRadians(140)) * naveSize * 0.6f;
        float lado2Y = naveY + (float) Math.sin(rad - Math.toRadians(140)) * naveSize * 0.6f;

        shape.triangle(frenteX, frenteY, lado1X, lado1Y, lado2X, lado2Y);

        shape.end();
    }

    @Override
    public void dispose() {
        shape.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Nave Espacial");
        config.setWindowedMode(800, 600);
        config.useVsync(true);
        new Lwjgl3Application(new NaveGame2(), config);
    }
}

