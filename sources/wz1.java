// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wz1 implements View.OnClickListener {
    public final /* synthetic */ yx1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public wz1(ChatActivityEnterView chatActivityEnterView, yx1 yx1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = yx1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.A2;
        yx1 yx1Var = this.a;
        if (yx1Var == null) {
            return;
        }
        chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
        e93 e93Var = chatActivityEnterView.i0;
        if (e93Var == null) {
            e93Var = new e93(this.b, R.drawable.input_notify_on);
            chatActivityEnterView.i0 = e93Var;
        }
        e93Var.a(chatActivityEnterView.Y2, true);
        imageView.setImageDrawable(chatActivityEnterView.i0);
        pq7.v1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
        h58.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, yx1Var.c(), true);
        yx1Var.o6();
        UndoView undoView = yx1Var.R3;
        if (undoView != null) {
            undoView.j(!chatActivityEnterView.Y2 ? 54 : 55, 0L, null);
        }
        if (chatActivityEnterView.Y2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(xo6.M0(i, str));
        chatActivityEnterView.F2(true);
    }
}
