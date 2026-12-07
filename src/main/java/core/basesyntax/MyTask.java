package core.basesyntax;

import java.util.concurrent.RecursiveTask;

public class MyTask extends RecursiveTask<Long> {
    public static final int THRESHOLD = 10;
    private int startPoint;
    private int finishPoint;

    public MyTask(int startPoint, int finishPoint) {
        this.startPoint = startPoint;
        this.finishPoint = finishPoint;
    }

    @Override
    protected Long compute() {
        if (finishPoint - startPoint <= THRESHOLD) {
            long finishNum = finishPoint - startPoint;
            long result = 0;
            long current = startPoint;
            for (int i = 0; i < finishNum; i++) {
                result += current;
                current++;
            }
            return result;
        } else {
            int middle = startPoint + (finishPoint - startPoint) / 2;

            MyTask leftTask = new MyTask(startPoint, middle);
            MyTask rightTask = new MyTask(middle, finishPoint);

            leftTask.fork();
            Long rightNum = rightTask.compute();
            Long leftNum = leftTask.join();

            return leftNum + rightNum;

        }
    }
}
