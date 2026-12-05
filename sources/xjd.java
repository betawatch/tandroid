// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xjd {
    public static final xjd a;
    public static final /* synthetic */ xjd[] b;

    static {
        xjd xjdVar = new xjd("DEFAULT", 0);
        a = xjdVar;
        b = new xjd[]{xjdVar, new xjd("SIGNED", 1), new xjd("FIXED", 2)};
    }

    public static xjd[] values() {
        return (xjd[]) b.clone();
    }
}
