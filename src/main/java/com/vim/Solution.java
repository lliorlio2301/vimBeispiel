package com.vim;

public class Solution {
  public String convert(String s, int numRows) {
    if (numRows == 1)
      return s;
    StringBuilder sb = new StringBuilder(s.length());
    int max_sprung = 2 * numRows - 2;
    int sprung = max_sprung;
    int position;

    for (int i = 0; i < numRows; i++) {
      position = i;
      sprung = (i + 1 != numRows) ? 2 * (numRows - (i + 1)) : max_sprung;
      while (position <= s.length() - 1 && position >= i) {
        sb.append(s.charAt(position));
        position += sprung;
        sprung = (sprung == max_sprung) ? sprung : max_sprung - sprung;
      }
    }
    return sb.toString();
  }
}
