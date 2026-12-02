// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class vff {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dnf dnfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dnfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dnfVar) != obj && atomicReferenceFieldUpdater.get(dnfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
