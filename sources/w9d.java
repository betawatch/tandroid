// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class w9d extends x9d {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ x9d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9d(x9d x9dVar, int i, int i2) {
        super((byte) 0);
        this.w = x9dVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        h9f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u9d
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // u9d
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // u9d
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // x9d, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final x9d subList(int i, int i2) {
        h9f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
