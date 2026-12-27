// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x9f extends y9f {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ y9f w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9f(y9f y9fVar, int i, int i2) {
        super((byte) 0);
        this.w = y9fVar;
        this.r = i;
        this.s = i2;
    }

    @Override // v9f
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qah.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // v9f
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override // v9f
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // y9f, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final y9f subList(int i, int i2) {
        qah.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
