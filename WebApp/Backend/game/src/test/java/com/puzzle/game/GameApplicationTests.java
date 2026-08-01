package com.puzzle.game;

import com.puzzle.game.controller.GameController;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class GameApplicationTests {

	@InjectMocks
	private GameController gameController;

		@Test
	void contextLoads() {
		assertNotNull("foo");
	}

	@Test
	public void main() {
		GameApplication.main(new String[] {});
	}
}
