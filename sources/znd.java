// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class znd {
    public static final znd a;
    public static final /* synthetic */ znd[] b;

    static {
        znd zndVar = new znd("DEFAULT", 0);
        a = zndVar;
        b = new znd[]{zndVar, new znd("SIGNED", 1), new znd("FIXED", 2)};
    }

    public static znd[] values() {
        return (znd[]) b.clone();
    }
}
