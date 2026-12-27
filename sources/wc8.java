// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wc8 implements m8, mhe {
    public final /* synthetic */ sd8 a;

    public /* synthetic */ wc8(sd8 sd8Var) {
        this.a = sd8Var;
    }

    @Override // mhe
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        sd8 sd8Var = this.a;
        sd8Var.V1 = true;
        ld8 e0 = sd8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        sd8Var.U(e0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        sd8 sd8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (sd8Var = this.a).n1) != null && o8Var.isShowing()) {
            sd8Var.n1.d(true);
        }
    }
}
