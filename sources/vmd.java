// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vmd extends ymd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ ymd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vmd(ymd ymdVar, int i, int i2) {
        super((byte) 1);
        this.r = ymdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zef.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // ijd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // ijd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // ijd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // ymd, java.util.List
    /* renamed from: l */
    public final ymd subList(int i, int i2) {
        zef.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
