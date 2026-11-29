// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vx1 implements View.OnClickListener {
    public final /* synthetic */ zv1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public vx1(ChatActivityEnterView chatActivityEnterView, zv1 zv1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = zv1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        zv1 zv1Var = this.a;
        if (zv1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        j53 j53Var = chatActivityEnterView.f0;
        if (j53Var == null) {
            j53Var = new j53(this.b, R.drawable.input_notify_on, brb.Nl);
            chatActivityEnterView.f0 = j53Var;
        }
        j53Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        ye7.t1(chatActivityEnterView.R).X3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        nr7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, zv1Var.c(), true);
        zv1Var.i6();
        UndoView undoView = zv1Var.N3;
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
        imageView.setContentDescription(nd6.M0(i, str));
        chatActivityEnterView.C2(true);
    }
}
