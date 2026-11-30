// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xq5 extends tdc {
    public final tdc b;
    public Object c;
    public tdc d;

    public xq5(tq5 tq5Var) {
        super((byte) 0);
        dd9 dd9Var = tq5Var.e;
        er5 er5Var = dd9Var.a;
        if (er5Var == null) {
            er5Var = dd9Var.c();
            dd9Var.a = er5Var;
        }
        this.b = er5Var.iterator();
        this.c = null;
        this.d = sw5.e;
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
            this.d = ((mq5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new nq5(obj, this.d.next());
    }
}
