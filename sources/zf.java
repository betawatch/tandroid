// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk b;

    public /* synthetic */ zf(dk dkVar, byte b) {
        this.a = b;
        this.b = dkVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        dk dkVar = this.b;
        switch (b) {
            case 0:
                dkVar.requestFocus();
                cm.H3(dkVar);
                break;
            case 1:
                dkVar.requestFocus();
                cm.H3(dkVar);
                break;
            default:
                cm.f3(new b1(dkVar, (byte) 12));
                break;
        }
    }
}
