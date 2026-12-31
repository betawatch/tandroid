// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class whi {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, oxg oxgVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(oxgVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(oxgVar) != obj && atomicReferenceFieldUpdater.get(oxgVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
