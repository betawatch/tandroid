// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class yyf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, h4g h4gVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(h4gVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(h4gVar) != obj && atomicReferenceFieldUpdater.get(h4gVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
