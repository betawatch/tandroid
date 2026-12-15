// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zo6 extends vs4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo6(l2c l2cVar, byte b) {
        super(l2cVar);
        this.f = b;
    }

    @Override // vs4, l2c
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                l2c l2cVar = this.e;
                int e = l2cVar.e(i, i2, z);
                return e == -1 ? l2cVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // vs4, l2c
    public final i2c f(int i, i2c i2cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, i2cVar, z);
                i2cVar.f = true;
                return i2cVar;
            default:
                return super.f(i, i2cVar, z);
        }
    }

    @Override // vs4, l2c
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                l2c l2cVar = this.e;
                int k = l2cVar.k(i, i2, z);
                return k == -1 ? l2cVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // vs4, l2c
    public final k2c m(int i, k2c k2cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, k2cVar, j);
                k2cVar.j = true;
                return k2cVar;
            default:
                return super.m(i, k2cVar, j);
        }
    }
}
