// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class x66 {
    public static final x66 a;
    public static final x66 b;
    public static final x66 c;
    public static final x66 d;
    public static final x66 e;
    public static final /* synthetic */ x66[] f;

    static {
        x66 x66Var = new x66("DESTROYED", 0);
        a = x66Var;
        x66 x66Var2 = new x66("INITIALIZED", 1);
        b = x66Var2;
        x66 x66Var3 = new x66("CREATED", 2);
        c = x66Var3;
        x66 x66Var4 = new x66("STARTED", 3);
        d = x66Var4;
        x66 x66Var5 = new x66("RESUMED", 4);
        e = x66Var5;
        f = new x66[]{x66Var, x66Var2, x66Var3, x66Var4, x66Var5};
    }

    public static x66 valueOf(String str) {
        return (x66) Enum.valueOf(x66.class, str);
    }

    public static x66[] values() {
        return (x66[]) f.clone();
    }
}
