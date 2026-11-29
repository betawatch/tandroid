// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w46 {
    public static final w46 a;
    public static final w46 b;
    public static final w46 c;
    public static final w46 d;
    public static final w46 e;
    public static final /* synthetic */ w46[] f;

    static {
        w46 w46Var = new w46("DESTROYED", 0);
        a = w46Var;
        w46 w46Var2 = new w46("INITIALIZED", 1);
        b = w46Var2;
        w46 w46Var3 = new w46("CREATED", 2);
        c = w46Var3;
        w46 w46Var4 = new w46("STARTED", 3);
        d = w46Var4;
        w46 w46Var5 = new w46("RESUMED", 4);
        e = w46Var5;
        f = new w46[]{w46Var, w46Var2, w46Var3, w46Var4, w46Var5};
    }

    public static w46 valueOf(String str) {
        return (w46) Enum.valueOf(w46.class, str);
    }

    public static w46[] values() {
        return (w46[]) f.clone();
    }
}
