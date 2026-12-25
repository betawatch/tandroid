// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yw5 {
    public static final yw5 a;
    public static final yw5 b;
    public static final /* synthetic */ yw5[] c;

    static {
        yw5 yw5Var = new yw5("BACK", 0);
        a = yw5Var;
        yw5 yw5Var2 = new yw5("MENU", 1);
        b = yw5Var2;
        c = new yw5[]{yw5Var, yw5Var2};
    }

    public static yw5 valueOf(String str) {
        return (yw5) Enum.valueOf(yw5.class, str);
    }

    public static yw5[] values() {
        return (yw5[]) c.clone();
    }
}
