// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z86 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d96 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ z86(d96 d96Var, boolean z, byte b) {
        this.a = b;
        this.b = d96Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        d96 d96Var = this.b;
        switch (b) {
            case 0:
                d96.A0(d96Var.getContext(), d96Var.m1, d96Var.r1, z);
                break;
            default:
                d96.A0(d96Var.getContext(), d96Var.m1, d96Var.r1, z);
                break;
        }
    }
}
