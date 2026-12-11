// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wz2 {
    public static final wz2 a;
    public static final wz2 b;
    public static final wz2 c;
    public static final wz2 d;
    public static final wz2 e;
    public static final /* synthetic */ wz2[] f;

    static {
        wz2 wz2Var = new wz2("CPU_ACQUIRED", 0);
        a = wz2Var;
        wz2 wz2Var2 = new wz2("BLOCKING", 1);
        b = wz2Var2;
        wz2 wz2Var3 = new wz2("PARKING", 2);
        c = wz2Var3;
        wz2 wz2Var4 = new wz2("DORMANT", 3);
        d = wz2Var4;
        wz2 wz2Var5 = new wz2("TERMINATED", 4);
        e = wz2Var5;
        f = new wz2[]{wz2Var, wz2Var2, wz2Var3, wz2Var4, wz2Var5};
    }

    public static wz2 valueOf(String str) {
        return (wz2) Enum.valueOf(wz2.class, str);
    }

    public static wz2[] values() {
        return (wz2[]) f.clone();
    }
}
