// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y39 {
    public static final y39 a;
    public static final /* synthetic */ y39[] b;

    static {
        y39 y39Var = new y39("DEFAULT", 0);
        a = y39Var;
        y39 y39Var2 = new y39("UNMETERED_ONLY", 1);
        y39 y39Var3 = new y39("UNMETERED_OR_DAILY", 2);
        y39 y39Var4 = new y39("FAST_IF_RADIO_AWAKE", 3);
        y39 y39Var5 = new y39("NEVER", 4);
        y39 y39Var6 = new y39("UNRECOGNIZED", 5);
        b = new y39[]{y39Var, y39Var2, y39Var3, y39Var4, y39Var5, y39Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, y39Var);
        sparseArray.put(1, y39Var2);
        sparseArray.put(2, y39Var3);
        sparseArray.put(3, y39Var4);
        sparseArray.put(4, y39Var5);
        sparseArray.put(-1, y39Var6);
    }

    public static y39 valueOf(String str) {
        return (y39) Enum.valueOf(y39.class, str);
    }

    public static y39[] values() {
        return (y39[]) b.clone();
    }
}
