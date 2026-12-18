// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fjc b;

    public /* synthetic */ vic(fjc fjcVar, byte b) {
        this.a = b;
        this.b = fjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ug6 ug6Var;
        byte b = this.a;
        fjc fjcVar = this.b;
        switch (b) {
            case 0:
                fjcVar.S = null;
                fjcVar.j();
                break;
            default:
                long j = fjcVar.b;
                if (!fjcVar.d && fjcVar.y > 0.0f && (ug6Var = (ug6) fjcVar.r.getLayoutManager()) != null && ug6Var.M0() >= fjcVar.s.c.size() - 3) {
                    if (!fjcVar.i()) {
                        khc khcVar = ep7.s1(fjcVar.a).m4;
                        long j2 = -j;
                        if (!khcVar.e(j2)) {
                            khcVar.o(j2);
                            break;
                        }
                    } else {
                        fjcVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
