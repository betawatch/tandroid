// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x39 {
    public static final x39 a;
    public static final /* synthetic */ x39[] b;

    static {
        x39 x39Var = new x39("DEFAULT", 0);
        a = x39Var;
        x39 x39Var2 = new x39("UNMETERED_ONLY", 1);
        x39 x39Var3 = new x39("UNMETERED_OR_DAILY", 2);
        x39 x39Var4 = new x39("FAST_IF_RADIO_AWAKE", 3);
        x39 x39Var5 = new x39("NEVER", 4);
        x39 x39Var6 = new x39("UNRECOGNIZED", 5);
        b = new x39[]{x39Var, x39Var2, x39Var3, x39Var4, x39Var5, x39Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, x39Var);
        sparseArray.put(1, x39Var2);
        sparseArray.put(2, x39Var3);
        sparseArray.put(3, x39Var4);
        sparseArray.put(4, x39Var5);
        sparseArray.put(-1, x39Var6);
    }

    public static x39 valueOf(String str) {
        return (x39) Enum.valueOf(x39.class, str);
    }

    public static x39[] values() {
        return (x39[]) b.clone();
    }
}
