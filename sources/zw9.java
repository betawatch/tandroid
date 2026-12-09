// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zw9 {
    public static final zw9 a;
    public static final zw9 b;
    public static final zw9 c;
    public static final /* synthetic */ zw9[] d;

    static {
        zw9 zw9Var = new zw9("HIGH", 0);
        a = zw9Var;
        zw9 zw9Var2 = new zw9("MEDIUM", 1);
        b = zw9Var2;
        zw9 zw9Var3 = new zw9("LOW", 2);
        c = zw9Var3;
        d = new zw9[]{zw9Var, zw9Var2, zw9Var3};
    }

    public static zw9 valueOf(String str) {
        return (zw9) Enum.valueOf(zw9.class, str);
    }

    public static zw9[] values() {
        return (zw9[]) d.clone();
    }
}
