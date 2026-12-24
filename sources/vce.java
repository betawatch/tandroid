// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vce {
    public static final vce a;
    public static final /* synthetic */ vce[] b;

    static {
        vce vceVar = new vce("DEFAULT", 0);
        a = vceVar;
        b = new vce[]{vceVar, new vce("SIGNED", 1), new vce("FIXED", 2)};
    }

    public static vce[] values() {
        return (vce[]) b.clone();
    }
}
