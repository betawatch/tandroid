// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xt9 {
    public static final xt9 a;
    public static final xt9 b;
    public static final xt9 c;
    public static final /* synthetic */ xt9[] d;

    static {
        xt9 xt9Var = new xt9("NETWORK_UNMETERED", 0);
        a = xt9Var;
        xt9 xt9Var2 = new xt9("DEVICE_IDLE", 1);
        b = xt9Var2;
        xt9 xt9Var3 = new xt9("DEVICE_CHARGING", 2);
        c = xt9Var3;
        d = new xt9[]{xt9Var, xt9Var2, xt9Var3};
    }

    public static xt9 valueOf(String str) {
        return (xt9) Enum.valueOf(xt9.class, str);
    }

    public static xt9[] values() {
        return (xt9[]) d.clone();
    }
}
