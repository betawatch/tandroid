// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vy1 implements ac9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public vy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ac9
    public final void c(int i, View view) {
        if (view instanceof aq0) {
            String command = ((aq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                rj.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new g11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            cw1 cw1Var = chatActivityEnterView.E3;
            if (cw1Var == null || !cw1Var.q5(view)) {
                rj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new uy1(this, command, (byte) 0));
            }
        }
    }
}
