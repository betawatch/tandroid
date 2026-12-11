// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zy1 implements me9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public zy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // me9
    public final void d(int i, View view) {
        if (view instanceof lq0) {
            String command = ((lq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                ck.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new q11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            hw1 hw1Var = chatActivityEnterView.E3;
            if (hw1Var == null || !hw1Var.r5(view)) {
                ck.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new tx1(this, command, (byte) 1));
            }
        }
    }
}
