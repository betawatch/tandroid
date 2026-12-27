// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xqf extends crf {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ crf e;

    public xqf(crf crfVar, int i, int i2) {
        this.e = crfVar;
        this.c = i;
        this.d = i2;
    }

    @Override // lqf
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bdh.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // lqf
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // lqf
    public final boolean l() {
        return true;
    }

    @Override // lqf
    public final Object[] m() {
        return this.e.m();
    }

    @Override // crf, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final crf subList(int i, int i2) {
        bdh.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
