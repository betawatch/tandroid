// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z76 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d86 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ z76(d86 d86Var, boolean z, byte b) {
        this.a = b;
        this.b = d86Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        d86 d86Var = this.b;
        switch (b) {
            case 0:
                d86.y0(d86Var.getContext(), d86Var.m1, d86Var.r1, z);
                break;
            default:
                d86.y0(d86Var.getContext(), d86Var.m1, d86Var.r1, z);
                break;
        }
    }
}
