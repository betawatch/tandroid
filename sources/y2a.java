// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y2a {
    public static final y2a a;
    public static final y2a b;
    public static final y2a c;
    public static final /* synthetic */ y2a[] d;

    static {
        y2a y2aVar = new y2a("NETWORK_UNMETERED", 0);
        a = y2aVar;
        y2a y2aVar2 = new y2a("DEVICE_IDLE", 1);
        b = y2aVar2;
        y2a y2aVar3 = new y2a("DEVICE_CHARGING", 2);
        c = y2aVar3;
        d = new y2a[]{y2aVar, y2aVar2, y2aVar3};
    }

    public static y2a valueOf(String str) {
        return (y2a) Enum.valueOf(y2a.class, str);
    }

    public static y2a[] values() {
        return (y2a[]) d.clone();
    }
}
