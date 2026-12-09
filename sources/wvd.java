// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wvd {
    public static final wvd a;
    public static final /* synthetic */ wvd[] b;

    static {
        wvd wvdVar = new wvd("DEFAULT", 0);
        a = wvdVar;
        b = new wvd[]{wvdVar, new wvd("SIGNED", 1), new wvd("FIXED", 2)};
    }

    public static wvd[] values() {
        return (wvd[]) b.clone();
    }
}
