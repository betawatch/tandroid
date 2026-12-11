// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class v4e extends c5e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ c5e e;

    public v4e(c5e c5eVar, int i, int i2) {
        this.e = c5eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        eff.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // p4e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // p4e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // p4e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // c5e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final c5e subList(int i, int i2) {
        eff.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
