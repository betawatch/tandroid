// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zs2 implements i7a {
    public final AtomicReference a;

    public zs2(r7a r7aVar) {
        this.a = new AtomicReference(r7aVar);
    }

    @Override // i7a
    public final Iterator iterator() {
        i7a i7aVar = (i7a) this.a.getAndSet(null);
        if (i7aVar != null) {
            return i7aVar.iterator();
        }
        fce.b("This sequence can be consumed only once.");
        return null;
    }
}
