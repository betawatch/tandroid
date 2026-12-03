// default package

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class xr8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(wr8.a, 0);
        hashMap.put(wr8.b, 1);
        hashMap.put(wr8.c, 2);
        for (wr8 wr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(wr8Var)).intValue(), wr8Var);
        }
    }

    public static int a(wr8 wr8Var) {
        Integer num = (Integer) b.get(wr8Var);
        if (num != null) {
            return num.intValue();
        }
        el4.h(wr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static wr8 b(int i) {
        wr8 wr8Var = (wr8) a.get(i);
        if (wr8Var != null) {
            return wr8Var;
        }
        pf6.i(ep9.j(i, "Unknown Priority for value "));
        return null;
    }
}
