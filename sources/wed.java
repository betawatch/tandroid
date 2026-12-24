// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wed implements Runnable {
    public final /* synthetic */ xed a;

    public wed(xed xedVar) {
        this.a = xedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        xed xedVar = this.a;
        WeakHashMap weakHashMap = xedVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new cj((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            xedVar.a();
        } else {
            xedVar.d.postDelayed(this, 250L);
        }
    }
}
