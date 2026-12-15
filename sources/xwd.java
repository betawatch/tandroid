// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xwd extends exd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ exd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwd(exd exdVar, int i, int i2) {
        super((byte) 4);
        this.w = exdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        agf.a(i, this.s);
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
    public final Object[] v() {
        return this.w.v();
    }

    @Override // exd, java.util.List
    /* renamed from: z */
    public final exd subList(int i, int i2) {
        agf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
