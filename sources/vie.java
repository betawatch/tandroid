// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vie extends bje {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ bje w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vie(bje bjeVar, int i, int i2) {
        super((byte) 5);
        this.w = bjeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ehf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // red
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // red
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // red
    public final Object[] x() {
        return this.w.x();
    }

    @Override // bje, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final bje subList(int i, int i2) {
        ehf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
