// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zz3 {
    public static final zz3 a;
    public static final zz3 b;
    public static final zz3 c;
    public static final /* synthetic */ zz3[] d;

    static {
        zz3 zz3Var = new zz3("NONE", 0);
        a = zz3Var;
        zz3 zz3Var2 = new zz3("VERTICAL", 1);
        b = zz3Var2;
        zz3 zz3Var3 = new zz3("FULL", 2);
        c = zz3Var3;
        d = new zz3[]{zz3Var, zz3Var2, zz3Var3};
    }

    public static zz3 valueOf(String str) {
        return (zz3) Enum.valueOf(zz3.class, str);
    }

    public static zz3[] values() {
        return (zz3[]) d.clone();
    }
}
