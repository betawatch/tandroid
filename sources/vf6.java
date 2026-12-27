// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vf6 {
    private static final /* synthetic */ vf6[] $VALUES;
    public static final tf6 Companion;
    public static final vf6 ON_ANY;
    public static final vf6 ON_CREATE;
    public static final vf6 ON_DESTROY;
    public static final vf6 ON_PAUSE;
    public static final vf6 ON_RESUME;
    public static final vf6 ON_START;
    public static final vf6 ON_STOP;

    static {
        vf6 vf6Var = new vf6("ON_CREATE", 0);
        ON_CREATE = vf6Var;
        vf6 vf6Var2 = new vf6("ON_START", 1);
        ON_START = vf6Var2;
        vf6 vf6Var3 = new vf6("ON_RESUME", 2);
        ON_RESUME = vf6Var3;
        vf6 vf6Var4 = new vf6("ON_PAUSE", 3);
        ON_PAUSE = vf6Var4;
        vf6 vf6Var5 = new vf6("ON_STOP", 4);
        ON_STOP = vf6Var5;
        vf6 vf6Var6 = new vf6("ON_DESTROY", 5);
        ON_DESTROY = vf6Var6;
        vf6 vf6Var7 = new vf6("ON_ANY", 6);
        ON_ANY = vf6Var7;
        $VALUES = new vf6[]{vf6Var, vf6Var2, vf6Var3, vf6Var4, vf6Var5, vf6Var6, vf6Var7};
        Companion = new tf6();
    }

    public static vf6 valueOf(String str) {
        return (vf6) Enum.valueOf(vf6.class, str);
    }

    public static vf6[] values() {
        return (vf6[]) $VALUES.clone();
    }

    public final wf6 a() {
        switch (uf6.a[ordinal()]) {
            case 1:
            case 2:
                return wf6.c;
            case 3:
            case 4:
                return wf6.d;
            case 5:
                return wf6.e;
            case 6:
                return wf6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
