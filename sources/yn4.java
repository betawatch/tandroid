// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo4 b;

    public /* synthetic */ yn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eo4 eo4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                vl0 vl0Var = new vl0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof psa) {
                    vl0Var.h1 = (psa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = wt2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (vl0.i1 * 5.0f));
                int i = xtb.n5;
                vub.X(textView, i, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((pf6.a0 ? 3 : 5) | 48);
                m.addView(textView, tye.d(-2, -1.0f, (pf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar = new f4a(parentActivity);
                f4aVar.setDelegate(new n17(vl0Var, textView, (byte) 8));
                f4aVar.setReportChanges(true);
                m.addView(f4aVar, tye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + vl0.k1);
                vub.X(textView2, i, null);
                op8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((pf6.a0 ? 3 : 5) | 48);
                m.addView(textView2, tye.d(-2, -1.0f, (pf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar2 = new f4a(parentActivity);
                byte b2 = 10;
                f4aVar2.setDelegate(new aj2(vl0Var, textView2, z, b2));
                f4aVar2.setReportChanges(true);
                m.addView(f4aVar2, tye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                vub.X(textView3, i, null);
                op8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((pf6.a0 ? 3 : 5) | 48);
                m.addView(textView3, tye.d(-2, -1.0f, (pf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar3 = new f4a(parentActivity);
                f4aVar3.setDelegate(new if9(vl0Var, b2));
                f4aVar3.setReportChanges(true);
                m.addView(f4aVar3, tye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new ul0(f4aVar, f4aVar3, f4aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                vl0Var.N = scrollView;
                vl0Var.show();
                eo4Var.c(false);
                break;
            case 1:
                mka.J();
                Toast.makeText(eo4Var.getContext(), pf6.M0(mka.E0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.m3((Activity) eo4Var.getContext(), false);
                break;
            default:
                eo4Var.n = true;
                try {
                    eo4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
