// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wvc b;

    public /* synthetic */ vvc(wvc wvcVar, byte b) {
        this.a = b;
        this.b = wvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wvc wvcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wvcVar.getResourceProvider(), wvcVar.getParentActivity());
                alertDialog$Builder.a.U = sc6.M0(2131742767, null);
                b00.u(null, 2131747550, alertDialog$Builder, null);
                break;
            default:
                wvcVar.b0();
                break;
        }
    }
}
