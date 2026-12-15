// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v79 {
    public static final v79 a;
    public static final /* synthetic */ v79[] b;

    static {
        v79 v79Var = new v79("DEFAULT", 0);
        a = v79Var;
        v79 v79Var2 = new v79("UNMETERED_ONLY", 1);
        v79 v79Var3 = new v79("UNMETERED_OR_DAILY", 2);
        v79 v79Var4 = new v79("FAST_IF_RADIO_AWAKE", 3);
        v79 v79Var5 = new v79("NEVER", 4);
        v79 v79Var6 = new v79("UNRECOGNIZED", 5);
        b = new v79[]{v79Var, v79Var2, v79Var3, v79Var4, v79Var5, v79Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, v79Var);
        sparseArray.put(1, v79Var2);
        sparseArray.put(2, v79Var3);
        sparseArray.put(3, v79Var4);
        sparseArray.put(4, v79Var5);
        sparseArray.put(-1, v79Var6);
    }

    public static v79 valueOf(String str) {
        return (v79) Enum.valueOf(v79.class, str);
    }

    public static v79[] values() {
        return (v79[]) b.clone();
    }
}
