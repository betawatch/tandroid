// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xgh {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ylh ylhVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ylhVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ylhVar) != obj && atomicReferenceFieldUpdater.get(ylhVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
