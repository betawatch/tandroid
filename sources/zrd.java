// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zrd extends esd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ esd e;

    public zrd(esd esdVar, int i, int i2) {
        this.e = esdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jdf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // nrd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // nrd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // nrd
    public final boolean l() {
        return true;
    }

    @Override // nrd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // esd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final esd subList(int i, int i2) {
        jdf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
