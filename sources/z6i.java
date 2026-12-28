// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z6i extends g9i {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ g9i r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6i(g9i g9iVar, int i, int i2) {
        super((byte) 2);
        this.r = g9iVar;
        this.h = i;
        this.n = i2;
    }

    @Override // gbg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v5i.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // gbg
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // gbg
    public final Object[] k() {
        return this.r.k();
    }

    @Override // g9i, java.util.List
    /* renamed from: l */
    public final g9i subList(int i, int i2) {
        v5i.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
