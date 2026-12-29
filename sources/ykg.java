// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ykg extends elg {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ elg e;

    public ykg(elg elgVar, int i, int i2) {
        this.e = elgVar;
        this.c = i;
        this.d = i2;
    }

    @Override // mkg
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l7i.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // mkg
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // mkg
    public final boolean l() {
        return true;
    }

    @Override // mkg
    public final Object[] m() {
        return this.e.m();
    }

    @Override // elg, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final elg subList(int i, int i2) {
        l7i.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
