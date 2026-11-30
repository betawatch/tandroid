// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zq5 extends tdc {
    public int b;
    public Object c;
    public final /* synthetic */ tdc d;

    public zq5(tdc tdcVar) {
        super((byte) 0);
        this.d = tdcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            yt7 yt7Var = (yt7) this.d.next();
            this.c = yt7Var.a;
            i = yt7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
