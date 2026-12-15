// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vud extends avd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ avd e;

    public vud(avd avdVar, int i, int i2) {
        this.e = avdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        igf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // jud
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // jud
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // jud
    public final boolean l() {
        return true;
    }

    @Override // jud
    public final Object[] m() {
        return this.e.m();
    }

    @Override // avd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final avd subList(int i, int i2) {
        igf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
