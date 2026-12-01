// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class yzd {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(vhc vhcVar) {
        boolean z;
        if (vhcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(vhcVar);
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
        Utilities.e.c(new jc((byte) 12));
    }

    public static void c(z01 z01Var) {
        if (z01Var == null || z01Var.d == null) {
            return;
        }
        b();
        z01 z01Var2 = (z01) d.get(z01Var.a);
        if (z01Var2 != null) {
            z01Var2.d = z01Var.d;
        } else {
            c.add(z01Var);
            d.put(z01Var.a, z01Var);
        }
        byte b2 = 11;
        gl.r(new jc(b2));
        gl.e3(new jc(b2), 1000L);
    }
}
