// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xee extends dfe {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ dfe w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xee(dfe dfeVar, int i, int i2) {
        super((byte) 5);
        this.w = dfeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ddf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // tad
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // tad
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // tad
    public final Object[] x() {
        return this.w.x();
    }

    @Override // dfe, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final dfe subList(int i, int i2) {
        ddf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
