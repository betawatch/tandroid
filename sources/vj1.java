// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vj1 {
    public final kq7 a;
    public final ConnectionsManager b;

    public vj1(int i) {
        this.a = kq7.w1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, qhe qheVar) {
        jhd jhdVar = new jhd();
        jhdVar.peer = this.a.n1(j);
        this.b.sendRequest(jhdVar, new sj1(qheVar, (byte) 0));
    }

    public final void b(long j, opc opcVar, qhe qheVar) {
        uj1 uj1Var = new uj1();
        kq7 kq7Var = this.a;
        kq7Var.C1(j);
        uj1Var.j = j;
        uj1Var.k = kq7Var.O0(Long.valueOf(-j));
        vo7 vo7Var = new vo7(uj1Var, opcVar, qheVar, (byte) 8);
        x0 x0Var = new x0(uj1Var, qheVar, (byte) 15);
        ConnectionsManager.getInstance(mfe.w0).sendRequest(new asc((byte) 25), new aq0((qhe) x0Var, kq7.w1(mfe.w0), (qhe) vo7Var, (byte) 1));
    }
}
