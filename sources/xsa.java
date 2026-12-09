// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xsa {
    public static final xsa a;
    public static final xsa b;
    public static final /* synthetic */ xsa[] c;

    static {
        xsa xsaVar = new xsa("DEFAULT", 0);
        a = xsaVar;
        xsa xsaVar2 = new xsa("RECORDING", 1);
        b = xsaVar2;
        c = new xsa[]{xsaVar, xsaVar2};
    }

    public static xsa valueOf(String str) {
        return (xsa) Enum.valueOf(xsa.class, str);
    }

    public static xsa[] values() {
        return (xsa[]) c.clone();
    }
}
