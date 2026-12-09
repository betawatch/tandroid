// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class y69 {
    public static final y69 a;
    public static final /* synthetic */ y69[] b;

    static {
        y69 y69Var = new y69("DEFAULT", 0);
        a = y69Var;
        y69 y69Var2 = new y69("UNMETERED_ONLY", 1);
        y69 y69Var3 = new y69("UNMETERED_OR_DAILY", 2);
        y69 y69Var4 = new y69("FAST_IF_RADIO_AWAKE", 3);
        y69 y69Var5 = new y69("NEVER", 4);
        y69 y69Var6 = new y69("UNRECOGNIZED", 5);
        b = new y69[]{y69Var, y69Var2, y69Var3, y69Var4, y69Var5, y69Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, y69Var);
        sparseArray.put(1, y69Var2);
        sparseArray.put(2, y69Var3);
        sparseArray.put(3, y69Var4);
        sparseArray.put(4, y69Var5);
        sparseArray.put(-1, y69Var6);
    }

    public static y69 valueOf(String str) {
        return (y69) Enum.valueOf(y69.class, str);
    }

    public static y69[] values() {
        return (y69[]) b.clone();
    }
}
