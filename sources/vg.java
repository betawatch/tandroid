// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk b;

    public /* synthetic */ vg(pk pkVar, byte b) {
        this.a = b;
        this.b = pkVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        pk pkVar = this.b;
        switch (b) {
            case 0:
                pkVar.requestFocus();
                nm.J3(pkVar);
                break;
            case 1:
                pkVar.requestFocus();
                nm.J3(pkVar);
                break;
            default:
                nm.h3(new b1(pkVar, (byte) 14));
                break;
        }
    }
}
