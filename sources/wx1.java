// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wx1 implements View.OnClickListener {
    public final /* synthetic */ bw1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public wx1(ChatActivityEnterView chatActivityEnterView, bw1 bw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = bw1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        bw1 bw1Var = this.a;
        if (bw1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        b63 b63Var = chatActivityEnterView.f0;
        if (b63Var == null) {
            b63Var = new b63(this.b, R.drawable.input_notify_on, lvb.Nl);
            chatActivityEnterView.f0 = b63Var;
        }
        b63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        kh7.s1(chatActivityEnterView.R).Z3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        qv7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, bw1Var.c(), true);
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView != null) {
            undoView.j(!chatActivityEnterView.V2 ? 54 : 55, 0L, null);
        }
        if (chatActivityEnterView.V2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(ag6.M0(i, str));
        chatActivityEnterView.w2(true);
    }
}
