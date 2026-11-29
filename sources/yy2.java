// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yy2 {
    public static final yy2 a;
    public static final yy2 b;
    public static final yy2 c;
    public static final yy2 d;
    public static final yy2 e;
    public static final /* synthetic */ yy2[] f;

    static {
        yy2 yy2Var = new yy2("CPU_ACQUIRED", 0);
        a = yy2Var;
        yy2 yy2Var2 = new yy2("BLOCKING", 1);
        b = yy2Var2;
        yy2 yy2Var3 = new yy2("PARKING", 2);
        c = yy2Var3;
        yy2 yy2Var4 = new yy2("DORMANT", 3);
        d = yy2Var4;
        yy2 yy2Var5 = new yy2("TERMINATED", 4);
        e = yy2Var5;
        f = new yy2[]{yy2Var, yy2Var2, yy2Var3, yy2Var4, yy2Var5};
    }

    public static yy2 valueOf(String str) {
        return (yy2) Enum.valueOf(yy2.class, str);
    }

    public static yy2[] values() {
        return (yy2[]) f.clone();
    }
}
