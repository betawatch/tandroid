// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class xci {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, phi phiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(phiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(phiVar) != obj && atomicReferenceFieldUpdater.get(phiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
