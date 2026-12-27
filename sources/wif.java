// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wif extends cjf {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ cjf w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wif(cjf cjfVar, int i, int i2) {
        super((byte) 3);
        this.w = cjfVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        iih.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // kbf
    public final Object[] r() {
        return this.w.r();
    }

    @Override // kbf
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // kbf
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // cjf, java.util.List
    /* renamed from: z */
    public final cjf subList(int i, int i2) {
        iih.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
