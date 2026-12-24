// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b7d b;

    public /* synthetic */ z6d(b7d b7dVar, byte b) {
        this.a = b;
        this.b = b7dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b7d b7dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b7dVar.getResourceProvider(), b7dVar.getParentActivity());
                alertDialog$Builder.a.U = wi6.M0(2131742595, null);
                o40.v(null, 2131747424, alertDialog$Builder, null);
                break;
            default:
                b7dVar.d0();
                break;
        }
    }
}
