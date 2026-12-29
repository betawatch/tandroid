// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zk2 {
    public static final zk2 a;
    public static final /* synthetic */ zk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    zk2 EF0;

    static {
        zk2 zk2Var = new zk2("UNKNOWN", 0);
        zk2 zk2Var2 = new zk2("ANDROID_FIREBASE", 1);
        a = zk2Var2;
        b = new zk2[]{zk2Var, zk2Var2};
    }

    public static zk2 valueOf(String str) {
        return (zk2) Enum.valueOf(zk2.class, str);
    }

    public static zk2[] values() {
        return (zk2[]) b.clone();
    }
}
