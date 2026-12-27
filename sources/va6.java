// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va6 implements m8, age {
    public final /* synthetic */ pb6 a;

    public /* synthetic */ va6(pb6 pb6Var) {
        this.a = pb6Var;
    }

    @Override // age
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        fb6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        pb6 pb6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (pb6Var = this.a).w1) != null && o8Var.isShowing()) {
            pb6Var.w1.d(true);
        }
    }
}
