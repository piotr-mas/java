import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import queue.QueueUsingTwoStacks;

@ExtendWith(MockitoExtension.class)
public class TestQueue {

    @InjectMocks
    private QueueUsingTwoStacks queue;
    @Test
    public void testQueue() {
        System.out.println("Is queue empty? " + queue.isEmpty());
    }
}
