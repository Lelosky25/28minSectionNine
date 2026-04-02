package com.in28minutes.spring.learn_spring_boot;
import com.in28minutes.spring.learn_spring_boot.game.MarioGame;
import com.in28minutes.spring.learn_spring_boot.game.GameRunner;
import com.in28minutes.spring.learn_spring_boot.game.PacManGame;
import com.in28minutes.spring.learn_spring_boot.game.SuperContraGame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class LearnSpringBootApplication {



	public static void main(String[] args) {
		ConfigurableApplicationContext context =
				SpringApplication.run(LearnSpringBootApplication.class, args);

		// MarioGame game = new MarioGame();
		//SuperContraGame game = new SuperContraGame();

		//MarioGame game = new MarioGame();
		//GameRunner runner = new GameRunner(game);

		GameRunner runner = context.getBean(GameRunner.class);

		runner.run();


	}


}
