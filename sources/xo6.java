// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xo6 extends vs4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xo6(j2c j2cVar, byte b) {
        super(j2cVar);
        this.f = b;
    }

    @Override // vs4, j2c
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j2c j2cVar = this.e;
                int e = j2cVar.e(i, i2, z);
                return e == -1 ? j2cVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // vs4, j2c
    public final g2c f(int i, g2c g2cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, g2cVar, z);
                g2cVar.f = true;
                return g2cVar;
            default:
                return super.f(i, g2cVar, z);
        }
    }

    @Override // vs4, j2c
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j2c j2cVar = this.e;
                int k = j2cVar.k(i, i2, z);
                return k == -1 ? j2cVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // vs4, j2c
    public final i2c m(int i, i2c i2cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, i2cVar, j);
                i2cVar.j = true;
                return i2cVar;
            default:
                return super.m(i, i2cVar, j);
        }
    }
}
