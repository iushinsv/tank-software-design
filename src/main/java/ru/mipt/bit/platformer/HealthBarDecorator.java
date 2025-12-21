package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.Texture;

/**
 * Декоратор для отображения полоски здоровья над объектом.
 * Использует паттерн Decorator.
 */
public class HealthBarDecorator implements Renderable {
    private final Renderable decoratedObject;
    private final HasHealth healthObject;

    // Константы для полоски здоровья
    private static final int BAR_WIDTH = 50;
    private static final int BAR_HEIGHT = 6;
    private static final int BAR_OFFSET_Y = 80; // Отступ над объектом

    // Статическая текстура для всех полосок
    private static Texture whiteTexture;

    public HealthBarDecorator(Renderable decoratedObject, HasHealth healthObject) {
        this.decoratedObject = decoratedObject;
        this.healthObject = healthObject;

        // Создаем белую текстуру один раз
        if (whiteTexture == null) {
            com.badlogic.gdx.graphics.Pixmap pixmap = new com.badlogic.gdx.graphics.Pixmap(1, 1, com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
            pixmap.setColor(com.badlogic.gdx.graphics.Color.WHITE);
            pixmap.fill();
            whiteTexture = new com.badlogic.gdx.graphics.Texture(pixmap);
            pixmap.dispose();
        }
    }

    @Override
    public void render(Batch batch, TiledMapTileLayer tileLayer) {
        // Сначала рендерим декорируемый объект
        decoratedObject.render(batch, tileLayer);

        // Затем рисуем полоску здоровья
        drawHealthBar(batch, tileLayer);
    }

    private void drawHealthBar(Batch batch, TiledMapTileLayer tileLayer) {
        // Получаем позицию объекта (предполагаем, что объект имеет позицию)
        if (decoratedObject instanceof Tank tank) {
            drawHealthBarForTank(batch, tileLayer, tank);
        } else if (decoratedObject instanceof AITank aiTank) {
            drawHealthBarForTank(batch, tileLayer, aiTank);
        }
    }

    private void drawHealthBarForTank(Batch batch, TiledMapTileLayer tileLayer, Tank tank) {
        // Получаем позицию тайла
        var tileCenter = ru.mipt.bit.platformer.util.GdxGameUtils.calculateTileCenter(
            tileLayer, tank.getPosition());

        // Позиция полоски (центр над танком)
        float barX = tileCenter.x - BAR_WIDTH / 2f;
        float barY = tileCenter.y + BAR_OFFSET_Y;

        // Фон полоски (темно-серый)
        batch.setColor(0.3f, 0.3f, 0.3f, 1f); // RGBA
        batch.draw(whiteTexture, barX - 1, barY - 1, BAR_WIDTH + 2, BAR_HEIGHT + 2);

        // Зеленая часть (текущее здоровье)
        float healthRatio = (float) healthObject.getHealth() / healthObject.getMaxHealth();
        batch.setColor(0f, 1f, 0f, 1f); // Зеленый
        batch.draw(whiteTexture, barX, barY, BAR_WIDTH * healthRatio, BAR_HEIGHT);

        // Красная часть (потерянное здоровье)
        if (healthRatio < 1.0f) {
            batch.setColor(1f, 0f, 0f, 1f); // Красный
            batch.draw(whiteTexture, barX + BAR_WIDTH * healthRatio, barY,
                BAR_WIDTH * (1.0f - healthRatio), BAR_HEIGHT);
        }

        // Сброс цвета
        batch.setColor(Color.WHITE);
    }
}
