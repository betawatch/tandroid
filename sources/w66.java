// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class w66 {
    public static final w66 a;
    public static final w66 b;
    public static final w66 c;
    public static final w66 d;
    public static final w66 e;
    public static final /* synthetic */ w66[] f;

    static {
        w66 w66Var = new w66("DESTROYED", 0);
        a = w66Var;
        w66 w66Var2 = new w66("INITIALIZED", 1);
        b = w66Var2;
        w66 w66Var3 = new w66("CREATED", 2);
        c = w66Var3;
        w66 w66Var4 = new w66("STARTED", 3);
        d = w66Var4;
        w66 w66Var5 = new w66("RESUMED", 4);
        e = w66Var5;
        f = new w66[]{w66Var, w66Var2, w66Var3, w66Var4, w66Var5};
    }

    public static w66 valueOf(String str) {
        return (w66) Enum.valueOf(w66.class, str);
    }

    public static w66[] values() {
        return (w66[]) f.clone();
    }
}
