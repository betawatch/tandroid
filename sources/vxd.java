// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vxd extends dyd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ dyd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vxd(dyd dydVar, int i, int i2) {
        super((byte) 2);
        this.w = dydVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wxf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // vqd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // vqd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // vqd
    public final Object[] v() {
        return this.w.v();
    }

    @Override // dyd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final dyd subList(int i, int i2) {
        wxf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
