// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vr2 {
    public static final vr2 a;
    public static final /* synthetic */ vr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    vr2 EF0;

    static {
        vr2 vr2Var = new vr2("NOT_SET", 0);
        vr2 vr2Var2 = new vr2("EVENT_OVERRIDE", 1);
        a = vr2Var2;
        b = new vr2[]{vr2Var, vr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, vr2Var);
        sparseArray.put(5, vr2Var2);
    }

    public static vr2 valueOf(String str) {
        return (vr2) Enum.valueOf(vr2.class, str);
    }

    public static vr2[] values() {
        return (vr2[]) b.clone();
    }
}
