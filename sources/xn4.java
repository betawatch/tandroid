// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do4 b;

    public /* synthetic */ xn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do4 do4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                vl0 vl0Var = new vl0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof osa) {
                    vl0Var.h1 = (osa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = wt2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (vl0.i1 * 5.0f));
                int i = wtb.n5;
                uub.X(textView, i, null);
                np8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((of6.a0 ? 3 : 5) | 48);
                m.addView(textView, sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                e4a e4aVar = new e4a(parentActivity);
                e4aVar.setDelegate(new m17(vl0Var, textView, (byte) 8));
                e4aVar.setReportChanges(true);
                m.addView(e4aVar, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + vl0.k1);
                uub.X(textView2, i, null);
                np8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((of6.a0 ? 3 : 5) | 48);
                m.addView(textView2, sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                e4a e4aVar2 = new e4a(parentActivity);
                byte b2 = 10;
                e4aVar2.setDelegate(new aj2(vl0Var, textView2, z, b2));
                e4aVar2.setReportChanges(true);
                m.addView(e4aVar2, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                uub.X(textView3, i, null);
                np8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((of6.a0 ? 3 : 5) | 48);
                m.addView(textView3, sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                e4a e4aVar3 = new e4a(parentActivity);
                e4aVar3.setDelegate(new hf9(vl0Var, b2));
                e4aVar3.setReportChanges(true);
                m.addView(e4aVar3, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new ul0(e4aVar, e4aVar3, e4aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                vl0Var.N = scrollView;
                vl0Var.show();
                do4Var.c(false);
                break;
            case 1:
                lka.J();
                Toast.makeText(do4Var.getContext(), of6.M0(lka.E0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.m3((Activity) do4Var.getContext(), false);
                break;
            default:
                do4Var.n = true;
                try {
                    do4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
