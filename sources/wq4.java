// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wq4 implements gg0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // gg0
    public final void a(boolean z) {
        synchronized (yq4.k) {
            ArrayList arrayList = new ArrayList(yq4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yq4 yq4Var = (yq4) obj;
                if (yq4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = yq4Var.i.iterator();
                    while (it.hasNext()) {
                        yq4 yq4Var2 = ((vq4) it.next()).a;
                        if (!z) {
                            ((ug3) yq4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
