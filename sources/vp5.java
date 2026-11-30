// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vp5 extends mcc {
    public int b;
    public Object c;
    public final /* synthetic */ mcc d;

    public vp5(mcc mccVar) {
        super((byte) 0);
        this.d = mccVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            qs7 qs7Var = (qs7) this.d.next();
            this.c = qs7Var.a;
            i = qs7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
