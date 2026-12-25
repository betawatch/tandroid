// default package

import android.graphics.PorterDuff;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class y9f {
    public static fu4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        fu4 fu4Var = a;
        if (z != (fu4Var != null)) {
            if (z) {
                fu4 fu4Var2 = new fu4(launchActivity);
                byte b = 2;
                fu4Var2.r = new au4(fu4Var2, b);
                fu4Var2.I = new ArrayList();
                du4 du4Var = new du4(fu4Var2);
                fu4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                fu4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                jo4 jo4Var = new jo4(launchActivity, du4Var);
                ((GestureDetector) jo4Var.b).setIsLongpressEnabled(false);
                xfa xfaVar = new xfa(fu4Var2, launchActivity, jo4Var, (byte) 15);
                fu4Var2.a = xfaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                f8c.s(imageView, d7c.I9, null, PorterDuff.Mode.SRC_IN);
                xfaVar.addView(imageView);
                xfaVar.setVisibility(8);
                fu4Var2.addView(xfaVar, eff.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                fu4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                fu4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(uo6.M0(2131751569, null));
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(24.0f), cn.M(19.0f), cn.M(24.0f), cn.M(19.0f));
                linearLayout.addView(textView, eff.o(-1, -2));
                un9 un9Var = new un9(launchActivity, null);
                fu4Var2.H = un9Var;
                un9Var.setLayoutManager(new bi6());
                un9Var.setAdapter(new ra2(fu4Var2, launchActivity));
                un9Var.setOnItemClickListener(new cp4(fu4Var2, b));
                linearLayout.addView(un9Var, eff.l(1.0f, -1, 0));
                fu4Var2.addView(linearLayout, eff.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                fu4Var2.d();
                fu4Var2.setFitsSystemWindows(true);
                fu4Var2.setWillNotDraw(false);
                a = fu4Var2;
                launchActivity.y0.addView(fu4Var2, new FrameLayout.LayoutParams(-1, -1));
                fu4 fu4Var3 = a;
                fu4Var3.a.setVisibility(0);
                h8b h8bVar = new h8b(new rt4(0.0f));
                h8bVar.m = bs1.k(1000.0f, 750.0f, 0.75f);
                h8bVar.b(new a40(fu4Var3, (byte) 4));
                h8bVar.h();
            } else {
                fu4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                xwa.t1 = z;
                xwa.z();
            }
        }
    }
}
