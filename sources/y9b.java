// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ zw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ y9b(pcb pcbVar, zw1 zw1Var, long j, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = zw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        zw1 zw1Var = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                w41 I = d51.b0(zw1Var).I(R.raw.forward, on6.M0(2131749810, null), cm.V2(on6.a0(null, null, 2131749811, pcbVar.p1(), gl3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                w41 I2 = d51.b0(zw1Var).I(R.raw.forward, on6.M0(2131749810, null), cm.V2(on6.a0(null, null, 2131749811, pcbVar.p1(), gl3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}
