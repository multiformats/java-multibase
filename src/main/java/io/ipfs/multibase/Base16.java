package io.ipfs.multibase;

public class Base16 {
  public static byte[] decode(String hex) {
    if (hex.length() % 2 == 1)
      throw new IllegalArgumentException(
          "Must have an even number of hex digits to convert to bytes!");
    byte[] res = new byte[hex.length() / 2];
    for (int i = 0; i < res.length; i++)
      res[i] = (byte) ((hexDigit(hex.charAt(2 * i)) << 4) | hexDigit(hex.charAt(2 * i + 1)));
    return res;
  }

  private static int hexDigit(char c) {
    if (c >= '0' && c <= '9') return c - '0';
    if (c >= 'a' && c <= 'f') return c - 'a' + 10;
    if (c >= 'A' && c <= 'F') return c - 'A' + 10;
    throw new IllegalArgumentException("Invalid character in Base16: '" + c + "'");
  }

  public static String encode(byte[] data) {
    return bytesToHex(data);
  }

  private static String[] HEX_DIGITS =
      new String[] {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};
  private static String[] HEX = new String[256];

  static {
    for (int i = 0; i < 256; i++) HEX[i] = HEX_DIGITS[(i >> 4) & 0xF] + HEX_DIGITS[i & 0xF];
  }

  public static String byteToHex(byte b) {
    return HEX[b & 0xFF];
  }

  public static String bytesToHex(byte[] data) {
    StringBuilder s = new StringBuilder();
    for (byte b : data) s.append(byteToHex(b));
    return s.toString();
  }
}
