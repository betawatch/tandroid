// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zv2 implements eja {
    public final AtomicReference a;

    public zv2(kja kjaVar) {
        this.a = new AtomicReference(kjaVar);
    }

    @Override // eja
    public final Iterator iterator() {
        eja ejaVar = (eja) this.a.getAndSet(null);
        if (ejaVar != null) {
            return ejaVar.iterator();
        }
        cub.b("This sequence can be consumed only once.");
        return null;
    }
}
