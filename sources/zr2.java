// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zr2 {
    public static final zr2 a;
    public static final /* synthetic */ zr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    zr2 EF0;

    static {
        zr2 zr2Var = new zr2("NOT_SET", 0);
        zr2 zr2Var2 = new zr2("EVENT_OVERRIDE", 1);
        a = zr2Var2;
        b = new zr2[]{zr2Var, zr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, zr2Var);
        sparseArray.put(5, zr2Var2);
    }

    public static zr2 valueOf(String str) {
        return (zr2) Enum.valueOf(zr2.class, str);
    }

    public static zr2[] values() {
        return (zr2[]) b.clone();
    }
}
