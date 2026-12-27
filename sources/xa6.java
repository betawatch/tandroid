// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ d5b c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xa6(d5b d5bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = d5bVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        d5b d5bVar = this.c;
        switch (b) {
            case 0:
                pb6 pb6Var = (pb6) d5bVar;
                if (pb6Var.F1 == ((db6) obj)) {
                    pb6Var.F1 = null;
                }
                pb6Var.l0(false);
                pb6Var.z0(i);
                break;
            default:
                sc8 sc8Var = (sc8) d5bVar;
                sc8Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    sc8Var.s0(false);
                }
                sc8Var.L0(i);
                break;
        }
    }
}
