// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class yde extends eee {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ eee w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yde(eee eeeVar, int i, int i2) {
        super((byte) 5);
        this.w = eeeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        dcf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u9d
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // u9d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // u9d
    public final Object[] x() {
        return this.w.x();
    }

    @Override // eee, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final eee subList(int i, int i2) {
        dcf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
