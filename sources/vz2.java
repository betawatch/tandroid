// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vz2 {
    public static final vz2 a;
    public static final vz2 b;
    public static final /* synthetic */ vz2[] c;

    static {
        vz2 vz2Var = new vz2("DEFAULT", 0);
        a = vz2Var;
        vz2 vz2Var2 = new vz2("LAZY", 1);
        vz2 vz2Var3 = new vz2("ATOMIC", 2);
        b = vz2Var3;
        c = new vz2[]{vz2Var, vz2Var2, vz2Var3, new vz2("UNDISPATCHED", 3)};
    }

    public static vz2 valueOf(String str) {
        return (vz2) Enum.valueOf(vz2.class, str);
    }

    public static vz2[] values() {
        return (vz2[]) c.clone();
    }
}
