// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl b;

    public /* synthetic */ yg(cl clVar, byte b) {
        this.a = b;
        this.b = clVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        cl clVar = this.b;
        switch (b) {
            case 0:
                clVar.requestFocus();
                an.J3(clVar);
                break;
            case 1:
                clVar.requestFocus();
                an.J3(clVar);
                break;
            default:
                an.h3(new b1(clVar, (byte) 14));
                break;
        }
    }
}
