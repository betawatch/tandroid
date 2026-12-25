// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xqd extends yqd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ yqd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqd(yqd yqdVar, int i, int i2) {
        super((byte) 0);
        this.w = yqdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // vqd
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zqf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // vqd
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override // vqd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // yqd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final yqd subList(int i, int i2) {
        zqf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
