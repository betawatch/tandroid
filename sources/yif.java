// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class yif {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, okf okfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(okfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(okfVar) != obj && atomicReferenceFieldUpdater.get(okfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
