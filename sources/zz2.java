// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zz2 {
    public static final zz2 a;
    public static final zz2 b;
    public static final zz2 c;
    public static final zz2 d;
    public static final zz2 e;
    public static final /* synthetic */ zz2[] f;

    static {
        zz2 zz2Var = new zz2("CPU_ACQUIRED", 0);
        a = zz2Var;
        zz2 zz2Var2 = new zz2("BLOCKING", 1);
        b = zz2Var2;
        zz2 zz2Var3 = new zz2("PARKING", 2);
        c = zz2Var3;
        zz2 zz2Var4 = new zz2("DORMANT", 3);
        d = zz2Var4;
        zz2 zz2Var5 = new zz2("TERMINATED", 4);
        e = zz2Var5;
        f = new zz2[]{zz2Var, zz2Var2, zz2Var3, zz2Var4, zz2Var5};
    }

    public static zz2 valueOf(String str) {
        return (zz2) Enum.valueOf(zz2.class, str);
    }

    public static zz2[] values() {
        return (zz2[]) f.clone();
    }
}
