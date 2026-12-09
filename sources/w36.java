// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w36 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ iva c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w36(iva ivaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = ivaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        iva ivaVar = this.c;
        switch (b) {
            case 0:
                o46 o46Var = (o46) ivaVar;
                if (o46Var.A1 == ((b46) obj)) {
                    o46Var.A1 = null;
                }
                o46Var.k0(false);
                o46Var.y0(i);
                break;
            default:
                y48 y48Var = (y48) ivaVar;
                y48Var.O1 = null;
                if (((boolean[]) obj)[0]) {
                    y48Var.s0(false);
                }
                y48Var.L0(i);
                break;
        }
    }
}
