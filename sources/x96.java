// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x96 {
    private static final /* synthetic */ x96[] $VALUES;
    public static final v96 Companion;
    public static final x96 ON_ANY;
    public static final x96 ON_CREATE;
    public static final x96 ON_DESTROY;
    public static final x96 ON_PAUSE;
    public static final x96 ON_RESUME;
    public static final x96 ON_START;
    public static final x96 ON_STOP;

    static {
        x96 x96Var = new x96("ON_CREATE", 0);
        ON_CREATE = x96Var;
        x96 x96Var2 = new x96("ON_START", 1);
        ON_START = x96Var2;
        x96 x96Var3 = new x96("ON_RESUME", 2);
        ON_RESUME = x96Var3;
        x96 x96Var4 = new x96("ON_PAUSE", 3);
        ON_PAUSE = x96Var4;
        x96 x96Var5 = new x96("ON_STOP", 4);
        ON_STOP = x96Var5;
        x96 x96Var6 = new x96("ON_DESTROY", 5);
        ON_DESTROY = x96Var6;
        x96 x96Var7 = new x96("ON_ANY", 6);
        ON_ANY = x96Var7;
        $VALUES = new x96[]{x96Var, x96Var2, x96Var3, x96Var4, x96Var5, x96Var6, x96Var7};
        Companion = new v96();
    }

    public static x96 valueOf(String str) {
        return (x96) Enum.valueOf(x96.class, str);
    }

    public static x96[] values() {
        return (x96[]) $VALUES.clone();
    }

    public final y96 a() {
        switch (w96.a[ordinal()]) {
            case 1:
            case 2:
                return y96.c;
            case 3:
            case 4:
                return y96.d;
            case 5:
                return y96.e;
            case 6:
                return y96.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
