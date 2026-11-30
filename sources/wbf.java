// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class wbf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ijf ijfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ijfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ijfVar) != obj && atomicReferenceFieldUpdater.get(ijfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
