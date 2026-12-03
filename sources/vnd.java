// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vnd extends ynd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ ynd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vnd(ynd yndVar, int i, int i2) {
        super((byte) 1);
        this.r = yndVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zff.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // ikd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // ikd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // ikd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // ynd, java.util.List
    /* renamed from: l */
    public final ynd subList(int i, int i2) {
        zff.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
