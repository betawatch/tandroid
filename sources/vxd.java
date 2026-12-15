// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vxd {
    public static final vxd a;
    public static final /* synthetic */ vxd[] b;

    static {
        vxd vxdVar = new vxd("DEFAULT", 0);
        a = vxdVar;
        b = new vxd[]{vxdVar, new vxd("SIGNED", 1), new vxd("FIXED", 2)};
    }

    public static vxd[] values() {
        return (vxd[]) b.clone();
    }
}
