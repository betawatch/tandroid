// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ywf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, mxf mxfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(mxfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(mxfVar) != obj && atomicReferenceFieldUpdater.get(mxfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
