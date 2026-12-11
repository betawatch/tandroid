// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yn6 extends fs4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yn6(j0c j0cVar, byte b) {
        super(j0cVar);
        this.f = b;
    }

    @Override // fs4, j0c
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j0c j0cVar = this.e;
                int e = j0cVar.e(i, i2, z);
                return e == -1 ? j0cVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // fs4, j0c
    public final g0c f(int i, g0c g0cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, g0cVar, z);
                g0cVar.f = true;
                return g0cVar;
            default:
                return super.f(i, g0cVar, z);
        }
    }

    @Override // fs4, j0c
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j0c j0cVar = this.e;
                int k = j0cVar.k(i, i2, z);
                return k == -1 ? j0cVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // fs4, j0c
    public final i0c m(int i, i0c i0cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, i0cVar, j);
                i0cVar.j = true;
                return i0cVar;
            default:
                return super.m(i, i0cVar, j);
        }
    }
}
