// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x86 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b96 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ x86(b96 b96Var, boolean z, byte b) {
        this.a = b;
        this.b = b96Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        b96 b96Var = this.b;
        switch (b) {
            case 0:
                b96.A0(b96Var.getContext(), b96Var.m1, b96Var.r1, z);
                break;
            default:
                b96.A0(b96Var.getContext(), b96Var.m1, b96Var.r1, z);
                break;
        }
    }
}
