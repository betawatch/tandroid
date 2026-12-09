// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vv3 {
    public static final vv3 a;
    public static final vv3 b;
    public static final vv3 c;
    public static final /* synthetic */ vv3[] d;

    static {
        vv3 vv3Var = new vv3("NONE", 0);
        a = vv3Var;
        vv3 vv3Var2 = new vv3("VERTICAL", 1);
        b = vv3Var2;
        vv3 vv3Var3 = new vv3("FULL", 2);
        c = vv3Var3;
        d = new vv3[]{vv3Var, vv3Var2, vv3Var3};
    }

    public static vv3 valueOf(String str) {
        return (vv3) Enum.valueOf(vv3.class, str);
    }

    public static vv3[] values() {
        return (vv3[]) d.clone();
    }
}
