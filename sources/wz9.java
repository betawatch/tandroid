// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class wz9 {
    public static final wz9 a;
    public static final wz9 b;
    public static final wz9 c;
    public static final /* synthetic */ wz9[] d;

    static {
        wz9 wz9Var = new wz9("HIGH", 0);
        a = wz9Var;
        wz9 wz9Var2 = new wz9("MEDIUM", 1);
        b = wz9Var2;
        wz9 wz9Var3 = new wz9("LOW", 2);
        c = wz9Var3;
        d = new wz9[]{wz9Var, wz9Var2, wz9Var3};
    }

    public static wz9 valueOf(String str) {
        return (wz9) Enum.valueOf(wz9.class, str);
    }

    public static wz9[] values() {
        return (wz9[]) d.clone();
    }
}
