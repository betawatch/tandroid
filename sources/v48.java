// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v48 implements m8, tmc {
    public final /* synthetic */ r58 a;

    public /* synthetic */ v48(r58 r58Var) {
        this.a = r58Var;
    }

    @Override // tmc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        r58 r58Var = this.a;
        r58Var.Q1 = true;
        j58 e0 = r58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        r58Var.U(e0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        r58 r58Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (r58Var = this.a).i1) != null && o8Var.isShowing()) {
            r58Var.i1.d(true);
        }
    }
}
