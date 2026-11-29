// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vr9 {
    public static final vr9 a;
    public static final vr9 b;
    public static final vr9 c;
    public static final /* synthetic */ vr9[] d;

    static {
        vr9 vr9Var = new vr9("HIGH", 0);
        a = vr9Var;
        vr9 vr9Var2 = new vr9("MEDIUM", 1);
        b = vr9Var2;
        vr9 vr9Var3 = new vr9("LOW", 2);
        c = vr9Var3;
        d = new vr9[]{vr9Var, vr9Var2, vr9Var3};
    }

    public static vr9 valueOf(String str) {
        return (vr9) Enum.valueOf(vr9.class, str);
    }

    public static vr9[] values() {
        return (vr9[]) d.clone();
    }
}
