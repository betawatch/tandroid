// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class w66 {
    private static final /* synthetic */ w66[] $VALUES;
    public static final u66 Companion;
    public static final w66 ON_ANY;
    public static final w66 ON_CREATE;
    public static final w66 ON_DESTROY;
    public static final w66 ON_PAUSE;
    public static final w66 ON_RESUME;
    public static final w66 ON_START;
    public static final w66 ON_STOP;

    static {
        w66 w66Var = new w66("ON_CREATE", 0);
        ON_CREATE = w66Var;
        w66 w66Var2 = new w66("ON_START", 1);
        ON_START = w66Var2;
        w66 w66Var3 = new w66("ON_RESUME", 2);
        ON_RESUME = w66Var3;
        w66 w66Var4 = new w66("ON_PAUSE", 3);
        ON_PAUSE = w66Var4;
        w66 w66Var5 = new w66("ON_STOP", 4);
        ON_STOP = w66Var5;
        w66 w66Var6 = new w66("ON_DESTROY", 5);
        ON_DESTROY = w66Var6;
        w66 w66Var7 = new w66("ON_ANY", 6);
        ON_ANY = w66Var7;
        $VALUES = new w66[]{w66Var, w66Var2, w66Var3, w66Var4, w66Var5, w66Var6, w66Var7};
        Companion = new u66();
    }

    public static w66 valueOf(String str) {
        return (w66) Enum.valueOf(w66.class, str);
    }

    public static w66[] values() {
        return (w66[]) $VALUES.clone();
    }

    public final x66 a() {
        switch (v66.a[ordinal()]) {
            case 1:
            case 2:
                return x66.c;
            case 3:
            case 4:
                return x66.d;
            case 5:
                return x66.e;
            case 6:
                return x66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
