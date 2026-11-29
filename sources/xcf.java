// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xcf extends fff {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ fff r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xcf(fff fffVar, int i, int i2) {
        super((byte) 2);
        this.r = fffVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        s9f.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // zgd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // zgd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // zgd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // fff, java.util.List
    /* renamed from: l */
    public final fff subList(int i, int i2) {
        s9f.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
