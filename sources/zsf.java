// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class zsf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, jbe jbeVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(jbeVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(jbeVar) != obj && atomicReferenceFieldUpdater.get(jbeVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
