// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ws5 extends khc {
    public final khc b;
    public Object c;
    public khc d;

    public ws5(ss5 ss5Var) {
        super((byte) 0);
        dg9 dg9Var = ss5Var.e;
        dt5 dt5Var = dg9Var.a;
        if (dt5Var == null) {
            dt5Var = dg9Var.c();
            dg9Var.a = dt5Var;
        }
        this.b = dt5Var.iterator();
        this.c = null;
        this.d = wy5.e;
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
            this.d = ((ls5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ms5(obj, this.d.next());
    }
}
