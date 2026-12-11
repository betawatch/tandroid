// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class wef {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, qxd qxdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(qxdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(qxdVar) != obj && atomicReferenceFieldUpdater.get(qxdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
