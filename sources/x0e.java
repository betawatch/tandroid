// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class x0e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(qic qicVar) {
        boolean z;
        if (qicVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(qicVar);
            z = true;
        }
        b();
        if (z) {
            return null;
        }
        return c;
    }

    public static void b() {
        if (a || b) {
            return;
        }
        a = true;
        c = new ArrayList();
        d = new LongSparseArray();
        Utilities.e.b(new sc((byte) 12));
    }

    public static void c(m11 m11Var) {
        if (m11Var == null || m11Var.d == null) {
            return;
        }
        b();
        m11 m11Var2 = (m11) d.get(m11Var.a);
        if (m11Var2 != null) {
            m11Var2.d = m11Var.d;
        } else {
            c.add(m11Var);
            d.put(m11Var.a, m11Var);
        }
        byte b2 = 11;
        pl.r(new sc(b2));
        pl.f3(new sc(b2), 1000L);
    }
}
