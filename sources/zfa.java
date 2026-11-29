// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dha b;

    public /* synthetic */ zfa(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dha dhaVar = this.b;
        switch (b) {
            case 0:
                dhaVar.v2 = true;
                tr4 tr4Var = dhaVar.t2;
                tr4Var.r.setText("");
                hm.E3(tr4Var.r);
                break;
            default:
                qi6 qi6Var = new qi6((byte) 24);
                if (!dhaVar.d) {
                    qi6Var.run();
                    break;
                } else {
                    tr4 tr4Var2 = dhaVar.t2;
                    if (tr4Var2 != null) {
                        hm.t1(tr4Var2.r);
                    }
                    hm.d3(qi6Var, 300L);
                    break;
                }
        }
    }
}
