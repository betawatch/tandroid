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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class woh {
    public static dq4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        dq4 dq4Var = a;
        boolean z3 = false;
        if (z != (dq4Var != null)) {
            if (z) {
                dq4 dq4Var2 = new dq4(launchActivity);
                byte b = 2;
                dq4Var2.r = new yp4(dq4Var2, b);
                dq4Var2.I = new ArrayList();
                bq4 bq4Var = new bq4(dq4Var2);
                dq4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                dq4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                cf3 cf3Var = new cf3(launchActivity, bq4Var);
                ((GestureDetector) cf3Var.b).setIsLongpressEnabled(false);
                p8a p8aVar = new p8a(dq4Var2, launchActivity, cf3Var, (byte) 16);
                dq4Var2.a = p8aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                ane.s(imageView, yle.I9, null, PorterDuff.Mode.SRC_IN);
                p8aVar.addView(imageView);
                p8aVar.setVisibility(8);
                dq4Var2.addView(p8aVar, euh.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                dq4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                dq4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(fj6.M0(2131751569, null));
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(24.0f), nm.M(19.0f), nm.M(24.0f), nm.M(19.0f));
                linearLayout.addView(textView, euh.o(-1, -2));
                ch9 ch9Var = new ch9(launchActivity, null);
                dq4Var2.H = ch9Var;
                ch9Var.setLayoutManager(new xb6());
                ch9Var.setAdapter(new n82(dq4Var2, launchActivity, z3, (byte) 7));
                ch9Var.setOnItemClickListener(new el4(dq4Var2, b));
                linearLayout.addView(ch9Var, euh.l(1.0f, -1, 0));
                dq4Var2.addView(linearLayout, euh.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                dq4Var2.d();
                dq4Var2.setFitsSystemWindows(true);
                dq4Var2.setWillNotDraw(false);
                a = dq4Var2;
                launchActivity.y0.addView(dq4Var2, new FrameLayout.LayoutParams(-1, -1));
                dq4 dq4Var3 = a;
                dq4Var3.a.setVisibility(0);
                sza szaVar = new sza(new pp4(0.0f));
                szaVar.m = oq1.k(1000.0f, 750.0f, 0.75f);
                szaVar.b(new j30(dq4Var3, (byte) 4));
                szaVar.h();
            } else {
                dq4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                apa.t1 = z;
                apa.z();
            }
        }
    }
}
