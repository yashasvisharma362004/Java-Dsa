import java.util.StringTokenizer;

class reverseWord
{
  public static void main(String[] args) 
  {
    String str = "Code Quotient Get Better at Coding";
    String strReverse;
    StringBuilder sb = new StringBuilder();
    StringTokenizer st = new StringTokenizer(str);

    while (st.hasMoreTokens()) 
    {
      sb.insert(0, st.nextToken());//means insert the words at begining index 0 code then quotient code
      if (st.hasMoreTokens())
        sb.insert(0, " ");
    }
    strReverse = sb.toString();
    System.out.println(strReverse);
  }
}

// class Main
// {
//   public static void main(String[] args) 
//   {
//     String str = "Code Quotient Get Better at Coding";
//     String[] tokens = str.split("\\s");  // white space '\s' as delimiter
//     StringBuilder sb = new StringBuilder();
//     for (int i = 0; i < tokens.length; ++i) 
//     {
//       sb.insert(0, tokens[i]);
//       if (i < tokens.length - 1)
//         sb.insert(0, " ");
//     }
//     String strReverse = sb.toString();
//     System.out.println(strReverse);
//   }
// }