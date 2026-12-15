// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zy1 implements sf9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public zy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // sf9
    public final void c(int i, View view) {
        if (view instanceof lq0) {
            String command = ((lq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new q11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            gw1 gw1Var = chatActivityEnterView.E3;
            if (gw1Var == null || !gw1Var.p5(view)) {
                dk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new ux1(this, command, (byte) 1));
            }
        }
    }
}
