// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wo6 extends us4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wo6(h2c h2cVar, byte b) {
        super(h2cVar);
        this.f = b;
    }

    @Override // us4, h2c
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                h2c h2cVar = this.e;
                int e = h2cVar.e(i, i2, z);
                return e == -1 ? h2cVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // us4, h2c
    public final e2c f(int i, e2c e2cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, e2cVar, z);
                e2cVar.f = true;
                return e2cVar;
            default:
                return super.f(i, e2cVar, z);
        }
    }

    @Override // us4, h2c
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                h2c h2cVar = this.e;
                int k = h2cVar.k(i, i2, z);
                return k == -1 ? h2cVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // us4, h2c
    public final g2c m(int i, g2c g2cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, g2cVar, j);
                g2cVar.j = true;
                return g2cVar;
            default:
                return super.m(i, g2cVar, j);
        }
    }
}
