// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vr5 extends afc {
    public int b;
    public Object c;
    public final /* synthetic */ afc d;

    public vr5(afc afcVar) {
        super((byte) 0);
        this.d = afcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            dv7 dv7Var = (dv7) this.d.next();
            this.c = dv7Var.a;
            i = dv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
