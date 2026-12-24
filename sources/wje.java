// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wje extends dke {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ dke e;

    public wje(dke dkeVar, int i, int i2) {
        this.e = dkeVar;
        this.c = i;
        this.d = i2;
    }

    @Override // qje
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ouf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // qje
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // qje
    public final Object[] l() {
        return this.e.l();
    }

    @Override // dke, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final dke subList(int i, int i2) {
        ouf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
