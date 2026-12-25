// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl b;

    public /* synthetic */ zg(dl dlVar, byte b) {
        this.a = b;
        this.b = dlVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        dl dlVar = this.b;
        switch (b) {
            case 0:
                dlVar.requestFocus();
                cn.I3(dlVar);
                break;
            case 1:
                dlVar.requestFocus();
                cn.I3(dlVar);
                break;
            default:
                cn.g3(new b1(dlVar, (byte) 14));
                break;
        }
    }
}
