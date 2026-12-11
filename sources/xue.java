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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class xue {
    public static so4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        so4 so4Var = a;
        byte b = 1;
        if (z != (so4Var != null)) {
            if (z) {
                so4 so4Var2 = new so4(launchActivity);
                so4Var2.r = new no4(so4Var2, (byte) 2);
                so4Var2.F = new ArrayList();
                qo4 qo4Var = new qo4(so4Var2);
                so4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                so4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                dd3 dd3Var = new dd3(launchActivity, qo4Var);
                ((GestureDetector) dd3Var.b).setIsLongpressEnabled(false);
                f6a f6aVar = new f6a(so4Var2, launchActivity, dd3Var, (byte) 15);
                so4Var2.a = f6aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                hxb.s(imageView, jwb.O9, null, PorterDuff.Mode.SRC_IN);
                f6aVar.addView(imageView);
                f6aVar.setVisibility(8);
                so4Var2.addView(f6aVar, b1f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                so4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                so4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(jh6.M0(2131751605, null));
                textView.setTypeface(am.o());
                textView.setPadding(am.M(24.0f), am.M(19.0f), am.M(24.0f), am.M(19.0f));
                linearLayout.addView(textView, b1f.o(-1, -2));
                ye9 ye9Var = new ye9(launchActivity, null);
                so4Var2.E = ye9Var;
                ye9Var.setLayoutManager(new pa6());
                ye9Var.setAdapter(new t82(so4Var2, launchActivity));
                ye9Var.setOnItemClickListener(new lk4(so4Var2, b));
                linearLayout.addView(ye9Var, b1f.l(1.0f, -1, 0));
                so4Var2.addView(linearLayout, b1f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                so4Var2.d();
                so4Var2.setFitsSystemWindows(true);
                so4Var2.setWillNotDraw(false);
                a = so4Var2;
                launchActivity.v0.addView(so4Var2, new FrameLayout.LayoutParams(-1, -1));
                so4 so4Var3 = a;
                so4Var3.a.setVisibility(0);
                zxa zxaVar = new zxa(new eo4(0.0f));
                zxaVar.m = kq1.l(1000.0f, 750.0f, 0.75f);
                zxaVar.b(new p20(so4Var3, (byte) 4));
                zxaVar.h();
            } else {
                so4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                uma.s1 = z;
                uma.x();
            }
        }
    }
}
