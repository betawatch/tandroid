// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w1g extends x1g {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ x1g w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1g(x1g x1gVar, int i, int i2) {
        super((byte) 0);
        this.w = x1gVar;
        this.r = i;
        this.s = i2;
    }

    @Override // u1g
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        x2i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u1g
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override // u1g
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // x1g, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final x1g subList(int i, int i2) {
        x2i.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
