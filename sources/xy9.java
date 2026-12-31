// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xy9 {
    public static final xy9 a;
    public static final xy9 b;
    public static final /* synthetic */ xy9[] c;

    static {
        xy9 xy9Var = new xy9("LINE", 0);
        a = xy9Var;
        xy9 xy9Var2 = new xy9("TAB", 1);
        b = xy9Var2;
        c = new xy9[]{xy9Var, xy9Var2};
    }

    public static xy9 valueOf(String str) {
        return (xy9) Enum.valueOf(xy9.class, str);
    }

    public static xy9[] values() {
        return (xy9[]) c.clone();
    }
}
