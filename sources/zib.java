// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zib implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    public /* synthetic */ zib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.Y0.x(3, false);
                gkbVar.r0 = null;
                break;
            default:
                vjb vjbVar = gkbVar.Y0;
                if (vjbVar != null) {
                    vjbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
