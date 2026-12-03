// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class x0e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(pic picVar) {
        boolean z;
        if (picVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(picVar);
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
        Utilities.e.c(new rc((byte) 12));
    }

    public static void c(l11 l11Var) {
        if (l11Var == null || l11Var.d == null) {
            return;
        }
        b();
        l11 l11Var2 = (l11) d.get(l11Var.a);
        if (l11Var2 != null) {
            l11Var2.d = l11Var.d;
        } else {
            c.add(l11Var);
            d.put(l11Var.a, l11Var);
        }
        byte b2 = 11;
        ol.r(new rc(b2));
        ol.e3(new rc(b2), 1000L);
    }
}
