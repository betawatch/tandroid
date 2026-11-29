// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zmd extends end {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ end e;

    public zmd(end endVar, int i, int i2) {
        this.e = endVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v7f.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // nmd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // nmd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // nmd
    public final boolean l() {
        return true;
    }

    @Override // nmd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // end, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final end subList(int i, int i2) {
        v7f.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
