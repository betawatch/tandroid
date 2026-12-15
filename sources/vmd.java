// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vmd {
    public static final vmd a;
    public static final /* synthetic */ vmd[] b;

    static {
        vmd vmdVar = new vmd("DEFAULT", 0);
        a = vmdVar;
        b = new vmd[]{vmdVar, new vmd("SIGNED", 1), new vmd("FIXED", 2)};
    }

    public static vmd[] values() {
        return (vmd[]) b.clone();
    }
}
