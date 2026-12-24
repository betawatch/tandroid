// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        s63 s63Var = chatActivityEnterView.f0;
        if (s63Var == null) {
            s63Var = new s63(this.b, R.drawable.input_notify_on);
            chatActivityEnterView.f0 = s63Var;
        }
        s63Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        pk7.u1(chatActivityEnterView.R).Z3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        vy7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, zv1Var.c(), true);
        zv1Var.h6();
        UndoView undoView = zv1Var.O3;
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
        imageView.setContentDescription(wi6.M0(i, str));
        chatActivityEnterView.x2(true);
    }
}
