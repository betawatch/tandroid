// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w31 {
    public static final w31 a;
    public static final w31 b;
    public static final w31 c;
    public static final /* synthetic */ w31[] d;

    static {
        w31 w31Var = new w31("SUSPEND", 0);
        a = w31Var;
        w31 w31Var2 = new w31("DROP_OLDEST", 1);
        b = w31Var2;
        w31 w31Var3 = new w31("DROP_LATEST", 2);
        c = w31Var3;
        d = new w31[]{w31Var, w31Var2, w31Var3};
    }

    public static w31 valueOf(String str) {
        return (w31) Enum.valueOf(w31.class, str);
    }

    public static w31[] values() {
        return (w31[]) d.clone();
    }
}
