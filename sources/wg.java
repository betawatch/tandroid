// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk b;

    public /* synthetic */ wg(rk rkVar, byte b) {
        this.a = b;
        this.b = rkVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        rk rkVar = this.b;
        switch (b) {
            case 0:
                rkVar.requestFocus();
                pm.J3(rkVar);
                break;
            case 1:
                rkVar.requestFocus();
                pm.J3(rkVar);
                break;
            default:
                pm.h3(new b1(rkVar, (byte) 14));
                break;
        }
    }
}
