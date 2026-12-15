// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yq5 {
    public static final yq5 a;
    public static final yq5 b;
    public static final /* synthetic */ yq5[] c;

    static {
        yq5 yq5Var = new yq5("BACK", 0);
        a = yq5Var;
        yq5 yq5Var2 = new yq5("MENU", 1);
        b = yq5Var2;
        c = new yq5[]{yq5Var, yq5Var2};
    }

    public static yq5 valueOf(String str) {
        return (yq5) Enum.valueOf(yq5.class, str);
    }

    public static yq5[] values() {
        return (yq5[]) c.clone();
    }
}
