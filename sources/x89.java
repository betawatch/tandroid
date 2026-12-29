// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x89 {
    public static final x89 a;
    public static final /* synthetic */ x89[] b;

    static {
        x89 x89Var = new x89("DEFAULT", 0);
        a = x89Var;
        x89 x89Var2 = new x89("UNMETERED_ONLY", 1);
        x89 x89Var3 = new x89("UNMETERED_OR_DAILY", 2);
        x89 x89Var4 = new x89("FAST_IF_RADIO_AWAKE", 3);
        x89 x89Var5 = new x89("NEVER", 4);
        x89 x89Var6 = new x89("UNRECOGNIZED", 5);
        b = new x89[]{x89Var, x89Var2, x89Var3, x89Var4, x89Var5, x89Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, x89Var);
        sparseArray.put(1, x89Var2);
        sparseArray.put(2, x89Var3);
        sparseArray.put(3, x89Var4);
        sparseArray.put(4, x89Var5);
        sparseArray.put(-1, x89Var6);
    }

    public static x89 valueOf(String str) {
        return (x89) Enum.valueOf(x89.class, str);
    }

    public static x89[] values() {
        return (x89[]) b.clone();
    }
}
