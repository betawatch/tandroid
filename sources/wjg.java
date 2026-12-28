// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wjg extends dkg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ dkg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjg(dkg dkgVar, int i, int i2) {
        super((byte) 4);
        this.w = dkgVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        y3i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u1g
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // u1g
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // u1g
    public final Object[] v() {
        return this.w.v();
    }

    @Override // dkg, java.util.List
    /* renamed from: z */
    public final dkg subList(int i, int i2) {
        y3i.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
