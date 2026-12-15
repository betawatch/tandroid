// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class z1d implements Runnable {
    public final /* synthetic */ a2d a;

    public z1d(a2d a2dVar) {
        this.a = a2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        a2d a2dVar = this.a;
        WeakHashMap weakHashMap = a2dVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            a2dVar.a();
        } else {
            a2dVar.d.postDelayed(this, 250L);
        }
    }
}
