// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class yji {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, hxg hxgVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(hxgVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(hxgVar) != obj && atomicReferenceFieldUpdater.get(hxgVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
