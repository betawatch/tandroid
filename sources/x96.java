// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x96 implements m8, uvc {
    public final /* synthetic */ ra6 a;

    public /* synthetic */ x96(ra6 ra6Var) {
        this.a = ra6Var;
    }

    @Override // uvc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        ga6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        ra6 ra6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ra6Var = this.a).v1) != null && o8Var.isShowing()) {
            ra6Var.v1.d(true);
        }
    }
}
