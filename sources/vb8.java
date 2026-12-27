// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vb8 implements m8, age {
    public final /* synthetic */ sc8 a;

    public /* synthetic */ vb8(sc8 sc8Var) {
        this.a = sc8Var;
    }

    @Override // age
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        sc8 sc8Var = this.a;
        sc8Var.V1 = true;
        lc8 e0 = sc8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        sc8Var.U(e0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        sc8 sc8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (sc8Var = this.a).n1) != null && o8Var.isShowing()) {
            sc8Var.n1.d(true);
        }
    }
}
