import java.util.Queue;
import java.util.Random;
import java.util.LinkedList;


public class CarQueue {
	Random rand = new Random();
	private Queue<Integer> queue = new LinkedList<Integer>();
	
	public CarQueue() {
		for (int i = 0; i < 6; i++) {
			queue.add(rand.nextInt(4));
		}
	}
	
	public void addToQueue() {
		Runnable run = new Runnable() {
			@Override
			public void run() {
				try {
					for (int i = 0; i < 10; i++) {
						queue.add(rand.nextInt(4));
						Thread.sleep(1000);
					}
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		};
		Thread thread = new Thread(run);
		thread.start();
	}
	
	public Integer deleteQueue() {
		if (queue.isEmpty()) {
			return null;
		}
		return queue.remove();
	}
}