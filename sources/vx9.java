// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vx9 {
    public static final vx9 a;
    public static final vx9 b;
    public static final /* synthetic */ vx9[] c;

    static {
        vx9 vx9Var = new vx9("FRONT", 0);
        a = vx9Var;
        vx9 vx9Var2 = new vx9("BACK", 1);
        b = vx9Var2;
        c = new vx9[]{vx9Var, vx9Var2};
    }

    public static vx9 valueOf(String str) {
        return (vx9) Enum.valueOf(vx9.class, str);
    }

    public static vx9[] values() {
        return (vx9[]) c.clone();
    }
}
