// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zua {
    public static final zua a;
    public static final zua b;
    public static final /* synthetic */ zua[] c;

    static {
        zua zuaVar = new zua("ICON", 0);
        a = zuaVar;
        zua zuaVar2 = new zua("TEXT", 1);
        b = zuaVar2;
        c = new zua[]{zuaVar, zuaVar2};
    }

    public static zua valueOf(String str) {
        return (zua) Enum.valueOf(zua.class, str);
    }

    public static zua[] values() {
        return (zua[]) c.clone();
    }
}
