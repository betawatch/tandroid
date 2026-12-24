// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ wm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.rc(false);
                break;
            default:
                zv1Var.rc(false);
                break;
        }
    }
}
