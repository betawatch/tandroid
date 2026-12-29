// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vp6 extends rt4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vp6(dqe dqeVar, byte b) {
        super(dqeVar);
        this.f = b;
    }

    @Override // rt4, dqe
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                dqe dqeVar = this.e;
                int e = dqeVar.e(i, i2, z);
                return e == -1 ? dqeVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // rt4, dqe
    public final aqe f(int i, aqe aqeVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, aqeVar, z);
                aqeVar.f = true;
                return aqeVar;
            default:
                return super.f(i, aqeVar, z);
        }
    }

    @Override // rt4, dqe
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                dqe dqeVar = this.e;
                int k = dqeVar.k(i, i2, z);
                return k == -1 ? dqeVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // rt4, dqe
    public final cqe m(int i, cqe cqeVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, cqeVar, j);
                cqeVar.j = true;
                return cqeVar;
            default:
                return super.m(i, cqeVar, j);
        }
    }
}
