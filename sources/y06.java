// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y06 extends jee {
    public final jee b;
    public Object c;
    public jee d;

    public y06(u06 u06Var) {
        super((byte) 0);
        this.b = u06Var.e.entrySet().iterator();
        this.c = null;
        this.d = i76.e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.hasNext() || this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((o06) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new p06(obj, this.d.next());
    }
}
