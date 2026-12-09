// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zn6 extends hs4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zn6(o0c o0cVar, byte b) {
        super(o0cVar);
        this.f = b;
    }

    @Override // hs4, o0c
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                o0c o0cVar = this.e;
                int e = o0cVar.e(i, i2, z);
                return e == -1 ? o0cVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // hs4, o0c
    public final l0c f(int i, l0c l0cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, l0cVar, z);
                l0cVar.f = true;
                return l0cVar;
            default:
                return super.f(i, l0cVar, z);
        }
    }

    @Override // hs4, o0c
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                o0c o0cVar = this.e;
                int k = o0cVar.k(i, i2, z);
                return k == -1 ? o0cVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // hs4, o0c
    public final n0c m(int i, n0c n0cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, n0cVar, j);
                n0cVar.j = true;
                return n0cVar;
            default:
                return super.m(i, n0cVar, j);
        }
    }
}
