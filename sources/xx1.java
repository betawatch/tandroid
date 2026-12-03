// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xx1 implements View.OnClickListener {
    public final /* synthetic */ cw1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public xx1(ChatActivityEnterView chatActivityEnterView, cw1 cw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = cw1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        cw1 cw1Var = this.a;
        if (cw1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        c63 c63Var = chatActivityEnterView.f0;
        if (c63Var == null) {
            c63Var = new c63(this.b, R.drawable.input_notify_on, wtb.Nl);
            chatActivityEnterView.f0 = c63Var;
        }
        c63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        ah7.s1(chatActivityEnterView.R).Z3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        fu7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, cw1Var.c(), true);
        cw1Var.i6();
        UndoView undoView = cw1Var.N3;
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
        imageView.setContentDescription(qf6.M0(i, str));
        chatActivityEnterView.x2(true);
    }
}
