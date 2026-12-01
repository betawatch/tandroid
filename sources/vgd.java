// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vgd extends dhd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ dhd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgd(dhd dhdVar, int i, int i2) {
        super((byte) 2);
        this.w = dhdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        cff.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u9d
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // u9d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // u9d
    public final Object[] v() {
        return this.w.v();
    }

    @Override // dhd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final dhd subList(int i, int i2) {
        cff.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
