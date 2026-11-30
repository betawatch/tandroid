// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xw1 implements View.OnClickListener {
    public final /* synthetic */ cv1 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ChatActivityEnterView c;

    public xw1(ChatActivityEnterView chatActivityEnterView, cv1 cv1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = cv1Var;
        this.b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        cv1 cv1Var = this.a;
        if (cv1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        l43 l43Var = chatActivityEnterView.f0;
        if (l43Var == null) {
            l43Var = new l43(this.b, R.drawable.input_notify_on, pqb.Nl);
            chatActivityEnterView.f0 = l43Var;
        }
        l43Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        ce7.s1(chatActivityEnterView.R).X3.edit().putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        dr7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, cv1Var.c(), true);
        cv1Var.h6();
        UndoView undoView = cv1Var.N3;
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
        imageView.setContentDescription(sc6.M0(i, str));
        chatActivityEnterView.y2(true);
    }
}
