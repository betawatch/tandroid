// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z96 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ m4b c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z96(m4b m4bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = m4bVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        m4b m4bVar = this.c;
        switch (b) {
            case 0:
                ra6 ra6Var = (ra6) m4bVar;
                if (ra6Var.E1 == ((ea6) obj)) {
                    ra6Var.E1 = null;
                }
                ra6Var.k0(false);
                ra6Var.y0(i);
                break;
            default:
                ic8 ic8Var = (ic8) m4bVar;
                ic8Var.S1 = null;
                if (((boolean[]) obj)[0]) {
                    ic8Var.s0(false);
                }
                ic8Var.L0(i);
                break;
        }
    }
}
