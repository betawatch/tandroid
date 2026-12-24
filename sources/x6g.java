// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x6g extends v7g {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ v7g r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6g(v7g v7gVar, int i, int i2) {
        super((byte) 3);
        this.r = v7gVar;
        this.h = i;
        this.n = i2;
    }

    @Override // r1e
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fxf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // r1e
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // r1e
    public final Object[] k() {
        return this.r.k();
    }

    @Override // v7g, java.util.List
    /* renamed from: l */
    public final v7g subList(int i, int i2) {
        fxf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
