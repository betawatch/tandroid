// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zx9 {
    public static final zx9 a;
    public static final zx9 b;
    public static final zx9 c;
    public static final /* synthetic */ zx9[] d;

    static {
        zx9 zx9Var = new zx9("HIGH", 0);
        a = zx9Var;
        zx9 zx9Var2 = new zx9("MEDIUM", 1);
        b = zx9Var2;
        zx9 zx9Var3 = new zx9("LOW", 2);
        c = zx9Var3;
        d = new zx9[]{zx9Var, zx9Var2, zx9Var3};
    }

    public static zx9 valueOf(String str) {
        return (zx9) Enum.valueOf(zx9.class, str);
    }

    public static zx9[] values() {
        return (zx9[]) d.clone();
    }
}
