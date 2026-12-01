// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zy1 implements Runnable {
    public final /* synthetic */ a87 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ a87 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public zy1(ChatActivityEnterView chatActivityEnterView, a87 a87Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, a87 a87Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = a87Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = a87Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.Q() > gl.M(20.0f) || chatActivityEnterView.U0()) {
            chatActivityEnterView.N0(false);
            gl.u1(chatActivityEnterView);
            gl.e3(this, 150L);
            return;
        }
        if (ov1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = gmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            a87 a87Var = this.d;
            x4d b = x4d.b(i, j, this.b, text, url, c ? 1 : 0, a87Var != null ? a87Var.k.id : 0, ov1Var == null ? 0L : ov1Var.i7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                pp0 pp0Var = chatActivityEnterView.m0;
                if (pp0Var != null) {
                    pp0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String E1 = user == null ? null : fg7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                fg7.s1(chatActivityEnterView.R);
                fg7.f5(E1, ov1Var);
            } else {
                ix0 ix0Var = new ix0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                ix0Var.m0 = chatActivityEnterView.D3;
                ix0Var.x(ov1Var, b);
                ix0Var.show();
            }
        }
    }
}
