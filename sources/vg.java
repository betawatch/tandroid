// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
