// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck b;

    public /* synthetic */ yf(ck ckVar, byte b) {
        this.a = b;
        this.b = ckVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        ck ckVar = this.b;
        switch (b) {
            case 0:
                ckVar.requestFocus();
                bm.H3(ckVar);
                break;
            case 1:
                ckVar.requestFocus();
                bm.H3(ckVar);
                break;
            default:
                bm.f3(new c1(ckVar, (byte) 12));
                break;
        }
    }
}
