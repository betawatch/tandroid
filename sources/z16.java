// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z16 implements k8, lic {
    public final /* synthetic */ s26 a;

    public /* synthetic */ z16(s26 s26Var) {
        this.a = s26Var;
    }

    @Override // lic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        i26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        s26 s26Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (s26Var = this.a).L1) != null && m8Var.isShowing()) {
            s26Var.L1.d(true);
        }
    }
}
