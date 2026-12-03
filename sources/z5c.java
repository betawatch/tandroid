// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6c b;

    public /* synthetic */ z5c(k6c k6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u86 u86Var;
        byte b = this.a;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                k6cVar.P = null;
                k6cVar.j();
                break;
            default:
                long j = k6cVar.b;
                if (!k6cVar.d && k6cVar.y > 0.0f && (u86Var = (u86) k6cVar.r.getLayoutManager()) != null && u86Var.M0() >= k6cVar.s.c.size() - 3) {
                    if (!k6cVar.i()) {
                        p4c p4cVar = yg7.s1(k6cVar.a).h4;
                        long j2 = -j;
                        if (!p4cVar.e(j2)) {
                            p4cVar.o(j2);
                            break;
                        }
                    } else {
                        k6cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
