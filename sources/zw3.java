// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zw3 {
    public static final zw3 a;
    public static final zw3 b;
    public static final zw3 c;
    public static final /* synthetic */ zw3[] d;

    static {
        zw3 zw3Var = new zw3("NONE", 0);
        a = zw3Var;
        zw3 zw3Var2 = new zw3("VERTICAL", 1);
        b = zw3Var2;
        zw3 zw3Var3 = new zw3("FULL", 2);
        c = zw3Var3;
        d = new zw3[]{zw3Var, zw3Var2, zw3Var3};
    }

    public static zw3 valueOf(String str) {
        return (zw3) Enum.valueOf(zw3.class, str);
    }

    public static zw3[] values() {
        return (zw3[]) d.clone();
    }
}
