// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class zu0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, uu0 uu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j2));
            str = ijc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j2));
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
        int M = ul.M(28.0f);
        int M2 = ul.M(28.0f);
        int i2 = svb.Ri;
        ShapeDrawable c0 = svb.c0(M, M2, svb.x0(null, i2, false));
        mwb M3 = qwb.M(i2);
        frameLayout2.setBackground(c0);
        qwb.j(frameLayout2, c0, M3, null, null);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setRoundRadius(ul.M(28.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(chat);
        gf0Var.g(chat, uc0Var);
        frameLayout2.addView(gf0Var, n0f.e(28, 28, 51));
        gf0 gf0Var2 = new gf0(activity);
        gf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.z9, false), PorterDuff.Mode.SRC_IN));
        gf0Var2.setAnimatedEmojiDrawable(jm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(gf0Var2, n0f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        tta ttaVar = new tta(activity);
        qwb.W(ttaVar, svb.j5, null);
        ttaVar.setTextSize(13);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.l(str, false);
        ttaVar.setWidthWrapContent(true);
        frameLayout2.addView(ttaVar, n0f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, n0f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = fg6.M0(2131752971, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M02;
        wdVar.U = fg6.M0(j2 >= 0 ? 2131752972 : 2131752973, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131745996, null), new xu0(zArr, i, j, j2, uu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
