// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c6b c;
    public final /* synthetic */ Object d;

    public /* synthetic */ za6(c6b c6bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = c6bVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        c6b c6bVar = this.c;
        switch (b) {
            case 0:
                rb6 rb6Var = (rb6) c6bVar;
                if (rb6Var.F1 == ((fb6) obj)) {
                    rb6Var.F1 = null;
                }
                rb6Var.l0(false);
                rb6Var.z0(i);
                break;
            default:
                sd8 sd8Var = (sd8) c6bVar;
                sd8Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    sd8Var.s0(false);
                }
                sd8Var.L0(i);
                break;
        }
    }
}
