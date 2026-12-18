// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wea implements i68, wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zea b;

    public /* synthetic */ wea(zea zeaVar, byte b) {
        this.a = b;
        this.b = zeaVar;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        zea zeaVar = this.b;
        zeaVar.e = I0;
        zeaVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        zeaVar.b.requestLayout();
        return cod.b;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        zea zeaVar = this.b;
        switch (b) {
            case 1:
                ee eeVar2 = zeaVar.h0;
                if (eeVar2 != null) {
                    eeVar2.dismiss();
                    break;
                }
                break;
            default:
                ee eeVar3 = zeaVar.h0;
                if (eeVar3 != null) {
                    eeVar3.dismiss();
                    zeaVar.h0 = null;
                }
                zeaVar.dismiss();
                break;
        }
    }
}
