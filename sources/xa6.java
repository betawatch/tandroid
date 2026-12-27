// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa6 implements m8, mhe {
    public final /* synthetic */ rb6 a;

    public /* synthetic */ xa6(rb6 rb6Var) {
        this.a = rb6Var;
    }

    @Override // mhe
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        hb6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        rb6 rb6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (rb6Var = this.a).w1) != null && o8Var.isShowing()) {
            rb6Var.w1.d(true);
        }
    }
}
