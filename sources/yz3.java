// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yz3 {
    public static final yz3 a;
    public static final yz3 b;
    public static final yz3 c;
    public static final /* synthetic */ yz3[] d;

    static {
        yz3 yz3Var = new yz3("NONE", 0);
        a = yz3Var;
        yz3 yz3Var2 = new yz3("VERTICAL", 1);
        b = yz3Var2;
        yz3 yz3Var3 = new yz3("FULL", 2);
        c = yz3Var3;
        d = new yz3[]{yz3Var, yz3Var2, yz3Var3};
    }

    public static yz3 valueOf(String str) {
        return (yz3) Enum.valueOf(yz3.class, str);
    }

    public static yz3[] values() {
        return (yz3[]) d.clone();
    }
}
