// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zx9 {
    public static final zx9 a;
    public static final zx9 b;
    public static final /* synthetic */ zx9[] c;

    static {
        zx9 zx9Var = new zx9("FRONT", 0);
        a = zx9Var;
        zx9 zx9Var2 = new zx9("BACK", 1);
        b = zx9Var2;
        c = new zx9[]{zx9Var, zx9Var2};
    }

    public static zx9 valueOf(String str) {
        return (zx9) Enum.valueOf(zx9.class, str);
    }

    public static zx9[] values() {
        return (zx9[]) c.clone();
    }
}
