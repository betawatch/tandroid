// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf5 b;

    public /* synthetic */ vf5(wf5 wf5Var, byte b) {
        this.a = b;
        this.b = wf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf5 wf5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = wf5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.h3(new vf5(wf5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = wf5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                wf5Var.b();
                break;
        }
    }
}
