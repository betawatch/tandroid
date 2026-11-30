// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vx9 {
    public static final vx9 a;
    public static final vx9 b;
    public static final vx9 c;
    public static final /* synthetic */ vx9[] d;

    static {
        vx9 vx9Var = new vx9("NETWORK_UNMETERED", 0);
        a = vx9Var;
        vx9 vx9Var2 = new vx9("DEVICE_IDLE", 1);
        b = vx9Var2;
        vx9 vx9Var3 = new vx9("DEVICE_CHARGING", 2);
        c = vx9Var3;
        d = new vx9[]{vx9Var, vx9Var2, vx9Var3};
    }

    public static vx9 valueOf(String str) {
        return (vx9) Enum.valueOf(vx9.class, str);
    }

    public static vx9[] values() {
        return (vx9[]) d.clone();
    }
}
