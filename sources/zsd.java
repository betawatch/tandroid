// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zsd extends gtd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ gtd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsd(gtd gtdVar, int i, int i2) {
        super((byte) 4);
        this.w = gtdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xbf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // sad
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // sad
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // sad
    public final Object[] v() {
        return this.w.v();
    }

    @Override // gtd, java.util.List
    /* renamed from: z */
    public final gtd subList(int i, int i2) {
        xbf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
