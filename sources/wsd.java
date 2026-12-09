// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wsd extends btd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ btd e;

    public wsd(btd btdVar, int i, int i2) {
        this.e = btdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jef.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // ksd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // ksd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // ksd
    public final boolean l() {
        return true;
    }

    @Override // ksd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // btd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final btd subList(int i, int i2) {
        jef.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
