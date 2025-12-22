package ru.mipt.bit.platformer;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.mipt.bit.platformer.util.TileMovement;

import static ru.mipt.bit.platformer.util.GdxGameUtils.getSingleLayer;

@Configuration
public class GameConfiguration {

    @Bean
    public InputHandler inputHandler() {
        return new InputHandler(new KeyboardInputScheme());
    }

    @Bean
    public LevelGenerator levelGenerator() {
        return new RandomLevelGenerator();
    }

    @Bean
    public TileMovement tileMovement() {
        // This will be initialized later in the launcher after LibGDX is ready
        return null;
    }

    @Bean
    public GameField gameField() {
        // This will be initialized later in the launcher after LibGDX is ready
        return null;
    }

    @Bean
    public BasicGameLevel gameLevel() {
        return new BasicGameLevel();
    }

    @Bean
    public GameDesktopLauncher gameDesktopLauncher() {
        return new GameDesktopLauncher();
    }

    // levelData will be created in the launcher after LibGDX is initialized

    // playerTank will be created in the launcher after LibGDX is initialized
}
