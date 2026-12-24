// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zkc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jlc b;

    public /* synthetic */ zkc(jlc jlcVar, byte b) {
        this.a = b;
        this.b = jlcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di6 di6Var;
        byte b = this.a;
        jlc jlcVar = this.b;
        switch (b) {
            case 0:
                jlcVar.S = null;
                jlcVar.j();
                break;
            default:
                long j = jlcVar.b;
                if (!jlcVar.d && jlcVar.y > 0.0f && (di6Var = (di6) jlcVar.r.getLayoutManager()) != null && di6Var.M0() >= jlcVar.s.c.size() - 3) {
                    if (!jlcVar.i()) {
                        qjc qjcVar = pq7.v1(jlcVar.a).m4;
                        long j2 = -j;
                        if (!qjcVar.f(j2)) {
                            qjcVar.p(j2);
                            break;
                        }
                    } else {
                        jlcVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
