// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
