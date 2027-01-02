// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vjg extends dkg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ dkg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjg(dkg dkgVar, int i, int i2) {
        super((byte) 2);
        this.w = dkgVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pni.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // adg
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // adg
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // adg
    public final Object[] v() {
        return this.w.v();
    }

    @Override // dkg, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final dkg subList(int i, int i2) {
        pni.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
