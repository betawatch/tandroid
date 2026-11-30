// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w09 {
    public static final w09 a;
    public static final /* synthetic */ w09[] b;

    static {
        w09 w09Var = new w09("DEFAULT", 0);
        a = w09Var;
        w09 w09Var2 = new w09("UNMETERED_ONLY", 1);
        w09 w09Var3 = new w09("UNMETERED_OR_DAILY", 2);
        w09 w09Var4 = new w09("FAST_IF_RADIO_AWAKE", 3);
        w09 w09Var5 = new w09("NEVER", 4);
        w09 w09Var6 = new w09("UNRECOGNIZED", 5);
        b = new w09[]{w09Var, w09Var2, w09Var3, w09Var4, w09Var5, w09Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, w09Var);
        sparseArray.put(1, w09Var2);
        sparseArray.put(2, w09Var3);
        sparseArray.put(3, w09Var4);
        sparseArray.put(4, w09Var5);
        sparseArray.put(-1, w09Var6);
    }

    public static w09 valueOf(String str) {
        return (w09) Enum.valueOf(w09.class, str);
    }

    public static w09[] values() {
        return (w09[]) b.clone();
    }
}
