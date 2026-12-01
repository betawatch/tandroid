// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class vef {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dmf dmfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dmfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dmfVar) != obj && atomicReferenceFieldUpdater.get(dmfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
