// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vjd extends wjd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ wjd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjd(wjd wjdVar, int i, int i2) {
        super((byte) 1);
        this.w = wjdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        dff.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // afd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // afd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // afd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // wjd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final wjd subList(int i, int i2) {
        dff.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
