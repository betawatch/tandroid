// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class vt0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, qt0 qt0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j2));
            str = jfc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j2));
            if (M0 == null) {
                str = "";
                chat = M0;
            } else {
                str = M0.title;
                chat = M0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = hl.M(28.0f);
        int M2 = hl.M(28.0f);
        int i2 = xrb.Ti;
        ShapeDrawable c0 = xrb.c0(M, M2, xrb.w0(null, i2, false));
        rsb M3 = vsb.M(i2);
        frameLayout2.setBackground(c0);
        vsb.j(frameLayout2, c0, M3, null, null);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(hl.M(28.0f));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(chat);
        de0Var.g(chat, rb0Var);
        frameLayout2.addView(de0Var, rwe.e(28, 28, 51));
        de0 de0Var2 = new de0(activity);
        de0Var2.setEmojiColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.z9, false), PorterDuff.Mode.SRC_IN));
        de0Var2.setAnimatedEmojiDrawable(wl.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(de0Var2, rwe.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        vsb.W(xpaVar, xrb.j5, null);
        xpaVar.setTextSize(13);
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.l(str, false);
        xpaVar.setWidthWrapContent(true);
        frameLayout2.addView(xpaVar, rwe.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, rwe.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = xd6.M0(2131752970, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M02;
        idVar.U = xd6.M0(j2 >= 0 ? 2131752971 : 2131752972, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131746040, null), new tt0(zArr, i, j, j2, qt0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
