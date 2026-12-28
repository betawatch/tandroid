// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class vsg {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(d8f d8fVar) {
        boolean z;
        if (d8fVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(d8fVar);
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
        Utilities.e.b(new sd((byte) 12));
    }

    public static void c(f21 f21Var) {
        if (f21Var == null || f21Var.d == null) {
            return;
        }
        b();
        f21 f21Var2 = (f21) d.get(f21Var.a);
        if (f21Var2 != null) {
            f21Var2.d = f21Var.d;
        } else {
            c.add(f21Var);
            d.put(f21Var.a, f21Var);
        }
        byte b2 = 11;
        nm.r(new sd(b2));
        nm.i3(new sd(b2), 1000L);
    }
}
