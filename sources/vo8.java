// default package

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vo8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(uo8.a, 0);
        hashMap.put(uo8.b, 1);
        hashMap.put(uo8.c, 2);
        for (uo8 uo8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(uo8Var)).intValue(), uo8Var);
        }
    }

    public static int a(uo8 uo8Var) {
        Integer num = (Integer) b.get(uo8Var);
        if (num != null) {
            return num.intValue();
        }
        zi4.g(uo8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static uo8 b(int i) {
        uo8 uo8Var = (uo8) a.get(i);
        if (uo8Var != null) {
            return uo8Var;
        }
        ld6.l(dja.j(i, "Unknown Priority for value "));
        return null;
    }
}
