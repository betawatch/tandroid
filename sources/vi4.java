// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vi4 implements gf0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // gf0
    public final void a(boolean z) {
        synchronized (xi4.k) {
            ArrayList arrayList = new ArrayList(xi4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xi4 xi4Var = (xi4) obj;
                if (xi4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = xi4Var.i.iterator();
                    while (it.hasNext()) {
                        xi4 xi4Var2 = ((ui4) it.next()).a;
                        if (!z) {
                            ((fb3) xi4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
