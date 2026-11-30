// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wz5 {
    public static final wz5 a;
    public static final wz5 b;
    public static final wz5 c;
    public static final wz5 d;
    public static final /* synthetic */ wz5[] e;

    static {
        wz5 wz5Var = new wz5("STATE_FULLY_HIDDEN", 0);
        a = wz5Var;
        wz5 wz5Var2 = new wz5("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = wz5Var2;
        wz5 wz5Var3 = new wz5("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = wz5Var3;
        wz5 wz5Var4 = new wz5("STATE_FULLY_VISIBLE", 3);
        d = wz5Var4;
        e = new wz5[]{wz5Var, wz5Var2, wz5Var3, wz5Var4};
    }

    public static wz5 valueOf(String str) {
        return (wz5) Enum.valueOf(wz5.class, str);
    }

    public static wz5[] values() {
        return (wz5[]) e.clone();
    }
}
