// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class y8e extends f9e {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ f9e w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8e(f9e f9eVar, int i, int i2) {
        super((byte) 4);
        this.w = f9eVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nsf.a(i, this.s);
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

    @Override // f9e, java.util.List
    /* renamed from: z */
    public final f9e subList(int i, int i2) {
        nsf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
