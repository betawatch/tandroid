// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class vu0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, qu0 qu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j2));
            str = nec.l(Y1);
            chat = Y1;
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j2));
            if (N0 == null) {
                str = "";
                chat = N0;
            } else {
                str = N0.title;
                chat = N0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int L = hm.L(28.0f);
        int L2 = hm.L(28.0f);
        int i2 = brb.Ti;
        ShapeDrawable c0 = brb.c0(L, L2, brb.w0(null, i2, false));
        wrb M = asb.M(i2);
        frameLayout2.setBackground(c0);
        asb.j(frameLayout2, c0, M, null, null);
        df0 df0Var = new df0(activity);
        df0Var.setRoundRadius(hm.L(28.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(chat);
        df0Var.g(chat, rc0Var);
        frameLayout2.addView(df0Var, dve.e(28, 28, 51));
        df0 df0Var2 = new df0(activity);
        df0Var2.setEmojiColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.z9, false), PorterDuff.Mode.SRC_IN));
        df0Var2.setAnimatedEmojiDrawable(wm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(df0Var2, dve.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        asb.W(yoaVar, brb.j5, null);
        yoaVar.setTextSize(13);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.l(str, false);
        yoaVar.setWidthWrapContent(true);
        frameLayout2.addView(yoaVar, dve.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, dve.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = nd6.M0(2131752946, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(j2 >= 0 ? 2131752947 : 2131752948, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131746016, null), new tu0(zArr, i, j, j2, qu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
