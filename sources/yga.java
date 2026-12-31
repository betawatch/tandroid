// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bia b;

    public /* synthetic */ yga(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                biaVar.u2 = true;
                vs4 vs4Var = biaVar.s2;
                vs4Var.r.setText("");
                pm.J3(vs4Var.r);
                break;
            default:
                uj6 uj6Var = new uj6((byte) 26);
                if (!biaVar.d) {
                    uj6Var.run();
                    break;
                } else {
                    vs4 vs4Var2 = biaVar.s2;
                    if (vs4Var2 != null) {
                        pm.x1(vs4Var2.r);
                    }
                    pm.i3(uj6Var, 300L);
                    break;
                }
        }
    }
}
