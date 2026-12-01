// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wr5 extends yec {
    public int b;
    public Object c;
    public final /* synthetic */ yec d;

    public wr5(yec yecVar) {
        super((byte) 0);
        this.d = yecVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            cv7 cv7Var = (cv7) this.d.next();
            this.c = cv7Var.a;
            i = cv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
