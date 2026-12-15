// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yzd {
    public static final yzd a;
    public static final /* synthetic */ yzd[] b;

    static {
        yzd yzdVar = new yzd("DEFAULT", 0);
        a = yzdVar;
        b = new yzd[]{yzdVar, new yzd("SIGNED", 1), new yzd("FIXED", 2)};
    }

    public static yzd[] values() {
        return (yzd[]) b.clone();
    }
}
