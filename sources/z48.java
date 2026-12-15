// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z48 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r58 b;

    public /* synthetic */ z48(r58 r58Var, byte b) {
        this.a = b;
        this.b = r58Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.s0(false);
                break;
            default:
                r58Var.s0(false);
                break;
        }
    }
}
