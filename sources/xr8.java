// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xr8 {
    public static final xr8 a;
    public static final xr8 b;
    public static final xr8 c;
    public static final /* synthetic */ xr8[] d;

    static {
        xr8 xr8Var = new xr8("DEFAULT", 0);
        a = xr8Var;
        xr8 xr8Var2 = new xr8("VERY_LOW", 1);
        b = xr8Var2;
        xr8 xr8Var3 = new xr8("HIGHEST", 2);
        c = xr8Var3;
        d = new xr8[]{xr8Var, xr8Var2, xr8Var3};
    }

    public static xr8 valueOf(String str) {
        return (xr8) Enum.valueOf(xr8.class, str);
    }

    public static xr8[] values() {
        return (xr8[]) d.clone();
    }
}
