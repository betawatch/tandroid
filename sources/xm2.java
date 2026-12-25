// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xm2 {
    public static final xm2 a;
    public static final /* synthetic */ xm2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    xm2 EF0;

    static {
        xm2 xm2Var = new xm2("NONE", 0);
        xm2 xm2Var2 = new xm2("ALL_JSON_OBJECTS", 1);
        xm2 xm2Var3 = new xm2("POLYMORPHIC", 2);
        a = xm2Var3;
        b = new xm2[]{xm2Var, xm2Var2, xm2Var3};
    }

    public static xm2 valueOf(String str) {
        return (xm2) Enum.valueOf(xm2.class, str);
    }

    public static xm2[] values() {
        return (xm2[]) b.clone();
    }
}
