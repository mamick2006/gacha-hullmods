package gacha_hullmods;

public final class IvRange {

  private IvRange() {
  }

  public static final String KEY = "gacha_iv_range";
  public static final int DEFAULT = 30;
  public static final int LOWEST = 1;
  public static final int HIGHEST = 45;
  public static final int STORED = 30;

  public static int clamp(int range) {
    return Math.max(LOWEST, Math.min(HIGHEST, range));
  }

  public static int percent(int stored, int range) {
    int size = Math.round(Math.abs(stored) * (float) clamp(range) / STORED);
    return stored < 0 ? -size : size;
  }
}
