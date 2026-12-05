// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zmd extends bnd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ bnd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zmd(bnd bndVar, int i, int i2) {
        super((byte) 0);
        this.r = bndVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xff.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // yld
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // yld
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // yld
    public final Object[] k() {
        return this.r.k();
    }

    @Override // bnd, java.util.List
    /* renamed from: l */
    public final bnd subList(int i, int i2) {
        xff.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
