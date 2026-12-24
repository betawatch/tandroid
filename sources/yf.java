// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                bm.I3(ckVar);
                break;
            case 1:
                ckVar.requestFocus();
                bm.I3(ckVar);
                break;
            default:
                bm.g3(new c1(ckVar, (byte) 12));
                break;
        }
    }
}
