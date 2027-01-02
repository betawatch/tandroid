// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk b;

    public /* synthetic */ zg(rk rkVar, byte b) {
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
