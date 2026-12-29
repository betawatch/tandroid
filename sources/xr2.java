// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xr2 {
    public static final xr2 a;
    public static final /* synthetic */ xr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    xr2 EF0;

    static {
        xr2 xr2Var = new xr2("NOT_SET", 0);
        xr2 xr2Var2 = new xr2("EVENT_OVERRIDE", 1);
        a = xr2Var2;
        b = new xr2[]{xr2Var, xr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, xr2Var);
        sparseArray.put(5, xr2Var2);
    }

    public static xr2 valueOf(String str) {
        return (xr2) Enum.valueOf(xr2.class, str);
    }

    public static xr2[] values() {
        return (xr2[]) b.clone();
    }
}
