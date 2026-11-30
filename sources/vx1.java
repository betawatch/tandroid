// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vx1 implements z89 {
    public final /* synthetic */ ChatActivityEnterView a;

    public vx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // z89
    public final void e(int i, View view) {
        if (view instanceof cp0) {
            String command = ((cp0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                ij.J(chatActivityEnterView.D3, chatActivityEnterView.F3, new i01(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            cv1 cv1Var = chatActivityEnterView.E3;
            if (cv1Var == null || !cv1Var.p5(view)) {
                ij.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new ux1(this, command, (byte) 0));
            }
        }
    }
}
