// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
