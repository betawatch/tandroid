// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class zgf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, szd szdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(szdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(szdVar) != obj && atomicReferenceFieldUpdater.get(szdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
