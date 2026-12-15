// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z6e extends g7e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ g7e e;

    public z6e(g7e g7eVar, int i, int i2) {
        this.e = g7eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jhf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // t6e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // t6e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // t6e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // g7e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final g7e subList(int i, int i2) {
        jhf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
