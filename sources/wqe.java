// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wqe extends psf {
    public final hsa a = new hsa((byte) 19);

    @Override // psf
    public final void a(Exception exc) {
        exc.printStackTrace();
        hsa hsaVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hsaVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) hsaVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new lqe(exc));
        if (list == null) {
            return;
        }
        synchronized (list) {
            for (Throwable th : list) {
                System.err.print("Suppressed: ");
                th.printStackTrace();
            }
        }
    }
}
