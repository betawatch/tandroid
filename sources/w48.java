// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w48 implements m8, vmc {
    public final /* synthetic */ s58 a;

    public /* synthetic */ w48(s58 s58Var) {
        this.a = s58Var;
    }

    @Override // vmc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        s58 s58Var = this.a;
        s58Var.Q1 = true;
        k58 e0 = s58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        s58Var.U(e0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        s58 s58Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (s58Var = this.a).i1) != null && o8Var.isShowing()) {
            s58Var.i1.d(true);
        }
    }
}
