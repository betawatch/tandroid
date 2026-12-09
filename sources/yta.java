// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yta {
    public static final yta a;
    public static final yta b;
    public static final /* synthetic */ yta[] c;

    static {
        yta ytaVar = new yta("ICON", 0);
        a = ytaVar;
        yta ytaVar2 = new yta("TEXT", 1);
        b = ytaVar2;
        c = new yta[]{ytaVar, ytaVar2};
    }

    public static yta valueOf(String str) {
        return (yta) Enum.valueOf(yta.class, str);
    }

    public static yta[] values() {
        return (yta[]) c.clone();
    }
}
