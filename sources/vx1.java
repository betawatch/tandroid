// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vx1 implements fa9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public vx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // fa9
    public final void d(int i, View view) {
        if (view instanceof cp0) {
            String command = ((cp0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                jj.J(chatActivityEnterView.D3, chatActivityEnterView.F3, new i01(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            cv1 cv1Var = chatActivityEnterView.E3;
            if (cv1Var == null || !cv1Var.p5(view)) {
                jj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new ux1(this, command, (byte) 0));
            }
        }
    }
}
