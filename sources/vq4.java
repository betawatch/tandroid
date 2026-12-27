// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vq4 implements gg0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // gg0
    public final void a(boolean z) {
        synchronized (xq4.k) {
            ArrayList arrayList = new ArrayList(xq4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xq4 xq4Var = (xq4) obj;
                if (xq4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = xq4Var.i.iterator();
                    while (it.hasNext()) {
                        xq4 xq4Var2 = ((uq4) it.next()).a;
                        if (!z) {
                            ((tg3) xq4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
