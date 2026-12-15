// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xnd {
    public static final xnd a;
    public static final /* synthetic */ xnd[] b;

    static {
        xnd xndVar = new xnd("DEFAULT", 0);
        a = xndVar;
        b = new xnd[]{xndVar, new xnd("SIGNED", 1), new xnd("FIXED", 2)};
    }

    public static xnd[] values() {
        return (xnd[]) b.clone();
    }
}
