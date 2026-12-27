// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vdg extends beg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ beg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdg(beg begVar, int i, int i2) {
        super((byte) 5);
        this.w = begVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uch.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // v9f
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // v9f
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // v9f
    public final Object[] x() {
        return this.w.x();
    }

    @Override // beg, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final beg subList(int i, int i2) {
        uch.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
