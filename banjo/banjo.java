public class Banjo {
  public static String areYouPlayingBanjo(String name) {
    System.out.println(name);
    String yes = "%s plays banjo";
    String no = "%s does not play banjo";
    String result = "";
    if(name.charAt(0) == 'R' || name.charAt(0) == 'r'){
      result = String.format(yes, name);
    }
    else{
      result = String.format(no, name);
    }
    return result;
  }
}
