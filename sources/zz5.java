// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zz5 extends xsc {
    public final xsc b;
    public Object c;
    public xsc d;

    public zz5(vz5 vz5Var) {
        super((byte) 0);
        this.b = vz5Var.e.entrySet().iterator();
        this.c = null;
        this.d = i66.e;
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
            this.d = ((pz5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new qz5(obj, this.d.next());
    }
}
