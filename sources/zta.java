// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zta {
    public static final zta a;
    public static final zta b;
    public static final /* synthetic */ zta[] c;

    static {
        zta ztaVar = new zta("DEFAULT", 0);
        a = ztaVar;
        zta ztaVar2 = new zta("RECORDING", 1);
        b = ztaVar2;
        c = new zta[]{ztaVar, ztaVar2};
    }

    public static zta valueOf(String str) {
        return (zta) Enum.valueOf(zta.class, str);
    }

    public static zta[] values() {
        return (zta[]) c.clone();
    }
}
