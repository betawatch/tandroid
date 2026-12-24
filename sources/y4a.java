// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y4a {
    public static final y4a a;
    public static final y4a b;
    public static final y4a c;
    public static final /* synthetic */ y4a[] d;

    static {
        y4a y4aVar = new y4a("NETWORK_UNMETERED", 0);
        a = y4aVar;
        y4a y4aVar2 = new y4a("DEVICE_IDLE", 1);
        b = y4aVar2;
        y4a y4aVar3 = new y4a("DEVICE_CHARGING", 2);
        c = y4aVar3;
        d = new y4a[]{y4aVar, y4aVar2, y4aVar3};
    }

    public static y4a valueOf(String str) {
        return (y4a) Enum.valueOf(y4a.class, str);
    }

    public static y4a[] values() {
        return (y4a[]) d.clone();
    }
}
