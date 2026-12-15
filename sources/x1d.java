// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class x1d implements Runnable {
    public final /* synthetic */ y1d a;

    public x1d(y1d y1dVar) {
        this.a = y1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        y1d y1dVar = this.a;
        WeakHashMap weakHashMap = y1dVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            y1dVar.a();
        } else {
            y1dVar.d.postDelayed(this, 250L);
        }
    }
}
