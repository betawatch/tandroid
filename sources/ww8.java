// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ww8 {
    public static final ww8 a;
    public static final ww8 b;
    public static final ww8 c;
    public static final /* synthetic */ ww8[] d;

    static {
        ww8 ww8Var = new ww8("DEFAULT", 0);
        a = ww8Var;
        ww8 ww8Var2 = new ww8("VERY_LOW", 1);
        b = ww8Var2;
        ww8 ww8Var3 = new ww8("HIGHEST", 2);
        c = ww8Var3;
        d = new ww8[]{ww8Var, ww8Var2, ww8Var3};
    }

    public static ww8 valueOf(String str) {
        return (ww8) Enum.valueOf(ww8.class, str);
    }

    public static ww8[] values() {
        return (ww8[]) d.clone();
    }
}
