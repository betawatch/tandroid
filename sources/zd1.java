// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ htb b;

    public /* synthetic */ zd1(htb htbVar, byte b) {
        this.a = b;
        this.b = htbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        htb htbVar = this.b;
        switch (b) {
            case 0:
                htbVar.n();
                break;
            case 1:
                htbVar.N0 = false;
                htbVar.O0 = TLObject.FLAG_31;
                htbVar.invalidate();
                htbVar.V0.setVisibility(0);
                htbVar.W0.setVisibility(0);
                break;
            default:
                qtb qtbVar = htbVar.V1;
                gtb gtbVar = qtbVar.b1;
                if (gtbVar != null) {
                    gtbVar.S = false;
                    gtbVar.b();
                    gtb gtbVar2 = qtbVar.b1;
                    gtbVar2.m(0L);
                    fbc fbcVar = gtbVar2.J;
                    if (fbcVar != null) {
                        fbcVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
