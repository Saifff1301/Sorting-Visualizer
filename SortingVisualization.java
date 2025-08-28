import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SortingVisualization extends JPanel {
    private int[] array;
    private int currentIndex = -1;
    private int comparingIndex = -1;

    public SortingVisualization(int size) {
        array = new int[size];
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(400);
        }
    }

 
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();
        int barWidth = width / array.length;
        for (int i = 0; i < array.length; i++) {
            if (i == currentIndex || i == comparingIndex) {
                g.setColor(Color.RED);
            } else {
                g.setColor(Color.BLUE);
            }
            int barHeight = array[i];
            g.fillRect(i * barWidth, height - barHeight, barWidth, barHeight);
        }
    }

    public void bubbleSort() throws InterruptedException {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                currentIndex = j;
                comparingIndex = j + 1;
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
                repaint();
                Thread.sleep(100);
            }
        }
        currentIndex = -1;
        comparingIndex = -1;
        repaint();
    }

    public void selectionSort() throws InterruptedException {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                comparingIndex = j;
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
                repaint();
                Thread.sleep(100);
            }
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
        currentIndex = -1;
        comparingIndex = -1;
        repaint();
    }

    public void insertionSort() throws InterruptedException {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                currentIndex = j;
                array[j + 1] = array[j];
                j = j - 1;
                repaint();
                Thread.sleep(100);
            }
            array[j + 1] = key;
        }
        currentIndex = -1;
        comparingIndex = -1;
        repaint();
    }

    public void mergeSort() throws InterruptedException {
        mergeSort(0, array.length - 1);
        currentIndex = -1;
        comparingIndex = -1;
        repaint();
    }

    private void mergeSort(int left, int right) throws InterruptedException {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(left, mid);
            mergeSort(mid + 1, right);
            merge(left, mid, right);
        }
    }

    private void merge(int left, int mid, int right) throws InterruptedException {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        System.arraycopy(array, left, leftArray, 0, n1);
        System.arraycopy(array, mid + 1, rightArray, 0, n2);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            currentIndex = k;
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
            repaint();
            Thread.sleep(100);
        }

        while (i < n1) {
            array[k] = leftArray[i];
            i++;
            k++;
            repaint();
            Thread.sleep(100);
        }

        while (j < n2) {
            array[k] = rightArray[j];
            j++;
            k++;
            repaint();
            Thread.sleep(100);
        }
    }

    public void quickSort() throws InterruptedException {
        quickSort(0, array.length - 1);
        currentIndex = -1;
        comparingIndex = -1;
        repaint();
    }

    private void quickSort(int low, int high) throws InterruptedException {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) throws InterruptedException {
        int pivot = array[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            comparingIndex = j;
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                repaint();
                Thread.sleep(100);
            }
        }
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sorting Visualization");
        SortingVisualization sortingPanel = new SortingVisualization(50);
        frame.add(sortingPanel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        new Thread(() -> {
            try {
                // Choose the sorting algorithm to visualize
                // sortingPanel.bubbleSort();
                //sortingPanel.selectionSort();
                // sortingPanel.insertionSort();
                sortingPanel.mergeSort();
                //sortingPanel.quickSort();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
