// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zjd extends akd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ akd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjd(akd akdVar, int i, int i2) {
        super((byte) 1);
        this.w = akdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hff.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // efd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // efd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // efd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // akd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final akd subList(int i, int i2) {
        hff.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
