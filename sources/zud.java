// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zud {
    public static final zud a;
    public static final /* synthetic */ zud[] b;

    static {
        zud zudVar = new zud("DEFAULT", 0);
        a = zudVar;
        b = new zud[]{zudVar, new zud("SIGNED", 1), new zud("FIXED", 2)};
    }

    public static zud[] values() {
        return (zud[]) b.clone();
    }
}
