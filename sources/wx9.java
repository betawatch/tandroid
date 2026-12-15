// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class wx9 {
    public static final wx9 a;
    public static final wx9 b;
    public static final wx9 c;
    public static final /* synthetic */ wx9[] d;

    static {
        wx9 wx9Var = new wx9("HIGH", 0);
        a = wx9Var;
        wx9 wx9Var2 = new wx9("MEDIUM", 1);
        b = wx9Var2;
        wx9 wx9Var3 = new wx9("LOW", 2);
        c = wx9Var3;
        d = new wx9[]{wx9Var, wx9Var2, wx9Var3};
    }

    public static wx9 valueOf(String str) {
        return (wx9) Enum.valueOf(wx9.class, str);
    }

    public static wx9[] values() {
        return (wx9[]) d.clone();
    }
}
