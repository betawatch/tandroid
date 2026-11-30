// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot9 b;

    public /* synthetic */ zs9(ot9 ot9Var, byte b) {
        this.a = b;
        this.b = ot9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ot9 ot9Var = this.b;
        switch (b) {
            case 0:
                ot9Var.K0 = null;
                break;
            default:
                ot9Var.dismiss();
                break;
        }
    }
}
