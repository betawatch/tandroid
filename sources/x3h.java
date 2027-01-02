// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class x3h {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, shb shbVar, tu0 tu0Var) {
        String str;
        jlb jlbVar;
        if (j2 >= 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j2));
            str = hif.l(b2);
            jlbVar = b2;
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j2));
            if (O0 == null) {
                str = "";
                jlbVar = O0;
            } else {
                str = O0.title;
                jlbVar = O0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pm.M(28.0f);
        int M2 = pm.M(28.0f);
        int i2 = eve.Li;
        ShapeDrawable a0 = eve.a0(M, M2, eve.v0(null, i2, false));
        bwe M3 = fwe.M(i2);
        frameLayout2.setBackground(a0);
        fwe.j(frameLayout2, a0, M3, null, null);
        vf0 vf0Var = new vf0(activity);
        vf0Var.setRoundRadius(pm.M(28.0f));
        md0 md0Var = new md0((ave) null);
        md0Var.n(jlbVar);
        vf0Var.h(jlbVar, md0Var);
        frameLayout2.addView(vf0Var, f2i.e(28, 28, 51));
        vf0 vf0Var2 = new vf0(activity);
        vf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.t9, false), PorterDuff.Mode.SRC_IN));
        vf0Var2.setAnimatedEmojiDrawable(en.m(i, shbVar.icon, null, 3));
        frameLayout2.addView(vf0Var2, f2i.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        nka nkaVar = new nka(activity);
        fwe.W(nkaVar, eve.d5, null);
        nkaVar.setTextSize(13);
        nkaVar.setEllipsizeByGradient(true);
        nkaVar.l(str, false);
        nkaVar.setWidthWrapContent(true);
        frameLayout2.addView(nkaVar, f2i.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, f2i.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = md6.M0(2131752940, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(j2 >= 0 ? 2131752941 : 2131752942, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131745852, null), new wu0(zArr, i, j, j2, tu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
