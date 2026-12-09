// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zta {
    public static final zta a;
    public static final zta b;
    public static final /* synthetic */ zta[] c;

    static {
        zta ztaVar = new zta("GLASS", 0);
        a = ztaVar;
        zta ztaVar2 = new zta("ACCENT", 1);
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
