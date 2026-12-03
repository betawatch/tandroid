// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class v66 {
    private static final /* synthetic */ v66[] $VALUES;
    public static final t66 Companion;
    public static final v66 ON_ANY;
    public static final v66 ON_CREATE;
    public static final v66 ON_DESTROY;
    public static final v66 ON_PAUSE;
    public static final v66 ON_RESUME;
    public static final v66 ON_START;
    public static final v66 ON_STOP;

    static {
        v66 v66Var = new v66("ON_CREATE", 0);
        ON_CREATE = v66Var;
        v66 v66Var2 = new v66("ON_START", 1);
        ON_START = v66Var2;
        v66 v66Var3 = new v66("ON_RESUME", 2);
        ON_RESUME = v66Var3;
        v66 v66Var4 = new v66("ON_PAUSE", 3);
        ON_PAUSE = v66Var4;
        v66 v66Var5 = new v66("ON_STOP", 4);
        ON_STOP = v66Var5;
        v66 v66Var6 = new v66("ON_DESTROY", 5);
        ON_DESTROY = v66Var6;
        v66 v66Var7 = new v66("ON_ANY", 6);
        ON_ANY = v66Var7;
        $VALUES = new v66[]{v66Var, v66Var2, v66Var3, v66Var4, v66Var5, v66Var6, v66Var7};
        Companion = new t66();
    }

    public static v66 valueOf(String str) {
        return (v66) Enum.valueOf(v66.class, str);
    }

    public static v66[] values() {
        return (v66[]) $VALUES.clone();
    }

    public final w66 a() {
        switch (u66.a[ordinal()]) {
            case 1:
            case 2:
                return w66.c;
            case 3:
            case 4:
                return w66.d;
            case 5:
                return w66.e;
            case 6:
                return w66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
