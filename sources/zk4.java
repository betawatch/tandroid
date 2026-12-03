// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zk4 implements me0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // me0
    public final void a(boolean z) {
        synchronized (bl4.k) {
            ArrayList arrayList = new ArrayList(bl4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bl4 bl4Var = (bl4) obj;
                if (bl4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = bl4Var.i.iterator();
                    while (it.hasNext()) {
                        bl4 bl4Var2 = ((yk4) it.next()).a;
                        if (!z) {
                            ((gd3) bl4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
