// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zlf extends bmf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ bmf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlf(bmf bmfVar, int i, int i2) {
        super((byte) 0);
        this.r = bmfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // ykf
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        lgh.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // ykf
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // ykf
    public final Object[] k() {
        return this.r.k();
    }

    @Override // bmf, java.util.List
    /* renamed from: l */
    public final bmf subList(int i, int i2) {
        lgh.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
