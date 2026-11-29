// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y4a extends d6 {
    public final /* synthetic */ r7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ z4a c;

    public y4a(z4a z4aVar, r7 r7Var, long j) {
        this.c = z4aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        a8 a8Var;
        a8 a8Var2;
        z4a z4aVar = this.c;
        vza vzaVar = z4aVar.T1;
        if (i != 1) {
            if (i == -1) {
                z4aVar.dismiss();
                return;
            }
            return;
        }
        bw5 bw5Var = z4aVar.Y1;
        if (bw5Var != null) {
            bw5Var.u();
        }
        bw5 G = bw5.G(z4aVar.c, z4aVar.J0, this.a);
        z4aVar.Y1 = G;
        long e = aec.h(z4aVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : de2.w(5, ye7.t1(z4aVar.a).N0(Long.valueOf(-j)));
        a8 a8Var3 = new a8(0, G.d, G.e, false, false);
        G.c(a8Var3);
        G.j();
        a8 g = G.g();
        g.setText(nd6.M0(2131750122, null));
        a8 g2 = G.g();
        g2.setText(nd6.M0(2131750126, null));
        a8 g3 = G.g();
        g3.setText(nd6.M0(2131750121, null));
        a8 g4 = G.g();
        g4.setText(nd6.M0(2131750123, null));
        if (w) {
            G.j();
            a8 g5 = G.g();
            g5.setText(nd6.M0(2131750128, null));
            a8 g6 = G.g();
            g6.setText(nd6.M0(2131750127, null));
            a8Var2 = g6;
            a8Var = g5;
        } else {
            a8Var = null;
            a8Var2 = null;
        }
        x4a x4aVar = new x4a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
        x4aVar.run();
        a8Var3.setOnClickListener(new y09(this, x4aVar, (byte) 8));
        uw8.j(g, vzaVar, x4aVar, 1);
        uw8.j(g2, vzaVar, x4aVar, 2);
        uw8.j(g3, vzaVar, x4aVar, 4);
        uw8.j(g4, vzaVar, x4aVar, 8);
        if (w) {
            uw8.j(a8Var, vzaVar, x4aVar, 256);
            uw8.j(a8Var2, vzaVar, x4aVar, 512);
        }
        G.e0 = true;
        G.J = false;
        G.s = (short) 0;
        G.a0();
    }
}
