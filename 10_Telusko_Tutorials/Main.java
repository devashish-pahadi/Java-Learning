class Operations {
  public int sum(int num1, int num2) {
    return num1 + num2;
  }
}


public class Main
{
  public static void main(String[] args)
  {
    Operations op = new Operations();
    int summed = op.sum(1, 2);
    System.out.println(summed);
  }
}

