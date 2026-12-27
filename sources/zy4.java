// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zy4 implements xy4 {
    public final /* synthetic */ az4 a;

    public zy4(az4 az4Var) {
        this.a = az4Var;
    }

    @Override // xy4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        az4 az4Var = this.a;
        ArrayList arrayList3 = az4Var.n;
        if (az4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + az4Var.a);
        }
        if (az4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            cg0 cg0Var = (cg0) w50.g(1, az4Var.d);
            az4Var.h = cg0Var;
            ArrayList arrayList4 = cg0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                xx4 xx4Var = ((qz4) obj).b;
                if (xx4Var != null) {
                    xx4Var.y = true;
                }
            }
            U = az4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(az4.F((cg0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    mvd.f();
                    return false;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        return U;
    }
}
