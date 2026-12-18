// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yy1 implements View.OnClickListener {
    public final /* synthetic */ zw1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public yy1(ChatActivityEnterView chatActivityEnterView, zw1 zw1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = zw1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.A2;
        zw1 zw1Var = this.a;
        if (zw1Var == null) {
            return;
        }
        chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
        a83 a83Var = chatActivityEnterView.i0;
        if (a83Var == null) {
            a83Var = new a83(this.b, R.drawable.input_notify_on, j6c.Fl);
            chatActivityEnterView.i0 = a83Var;
        }
        a83Var.a(chatActivityEnterView.Y2, true);
        imageView.setImageDrawable(chatActivityEnterView.i0);
        ep7.s1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
        t38.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, zw1Var.c(), true);
        zw1Var.o6();
        UndoView undoView = zw1Var.Q3;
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
        imageView.setContentDescription(on6.M0(i, str));
        chatActivityEnterView.z2(true);
    }
}
