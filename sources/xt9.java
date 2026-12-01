// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xt9 {
    public static final xt9 a;
    public static final xt9 b;
    public static final xt9 c;
    public static final /* synthetic */ xt9[] d;

    static {
        xt9 xt9Var = new xt9("HIGH", 0);
        a = xt9Var;
        xt9 xt9Var2 = new xt9("MEDIUM", 1);
        b = xt9Var2;
        xt9 xt9Var3 = new xt9("LOW", 2);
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
