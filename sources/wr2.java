// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wr2 {
    public static final wr2 a;
    public static final /* synthetic */ wr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wr2 EF0;

    static {
        wr2 wr2Var = new wr2("NOT_SET", 0);
        wr2 wr2Var2 = new wr2("EVENT_OVERRIDE", 1);
        a = wr2Var2;
        b = new wr2[]{wr2Var, wr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, wr2Var);
        sparseArray.put(5, wr2Var2);
    }

    public static wr2 valueOf(String str) {
        return (wr2) Enum.valueOf(wr2.class, str);
    }

    public static wr2[] values() {
        return (wr2[]) b.clone();
    }
}
