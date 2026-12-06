// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zz2 {
    public static final zz2 a;
    public static final zz2 b;
    public static final /* synthetic */ zz2[] c;

    static {
        zz2 zz2Var = new zz2("DEFAULT", 0);
        a = zz2Var;
        zz2 zz2Var2 = new zz2("LAZY", 1);
        zz2 zz2Var3 = new zz2("ATOMIC", 2);
        b = zz2Var3;
        c = new zz2[]{zz2Var, zz2Var2, zz2Var3, new zz2("UNDISPATCHED", 3)};
    }

    public static zz2 valueOf(String str) {
        return (zz2) Enum.valueOf(zz2.class, str);
    }

    public static zz2[] values() {
        return (zz2[]) c.clone();
    }
}
