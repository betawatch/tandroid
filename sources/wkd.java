// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wkd {
    public static final wkd a;
    public static final /* synthetic */ wkd[] b;

    static {
        wkd wkdVar = new wkd("DEFAULT", 0);
        a = wkdVar;
        b = new wkd[]{wkdVar, new wkd("SIGNED", 1), new wkd("FIXED", 2)};
    }

    public static wkd[] values() {
        return (wkd[]) b.clone();
    }
}
