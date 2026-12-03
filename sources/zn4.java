// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo4 b;

    public /* synthetic */ zn4(fo4 fo4Var, byte b) {
        this.a = b;
        this.b = fo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo4 fo4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                wl0 wl0Var = new wl0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof psa) {
                    wl0Var.h1 = (psa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = zt2.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (wl0.i1 * 5.0f));
                int i = wtb.n5;
                uub.X(textView, i, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((qf6.a0 ? 3 : 5) | 48);
                l.addView(textView, sye.d(-2, -1.0f, (qf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar = new f4a(parentActivity);
                f4aVar.setDelegate(new o17(wl0Var, textView, (byte) 8));
                f4aVar.setReportChanges(true);
                l.addView(f4aVar, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + wl0.k1);
                uub.X(textView2, i, null);
                op8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((qf6.a0 ? 3 : 5) | 48);
                l.addView(textView2, sye.d(-2, -1.0f, (qf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar2 = new f4a(parentActivity);
                byte b2 = 10;
                f4aVar2.setDelegate(new bj2(wl0Var, textView2, z, b2));
                f4aVar2.setReportChanges(true);
                l.addView(f4aVar2, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                uub.X(textView3, i, null);
                op8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((qf6.a0 ? 3 : 5) | 48);
                l.addView(textView3, sye.d(-2, -1.0f, (qf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f4a f4aVar3 = new f4a(parentActivity);
                f4aVar3.setDelegate(new if9(wl0Var, b2));
                f4aVar3.setReportChanges(true);
                l.addView(f4aVar3, sye.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new vl0(f4aVar, f4aVar3, f4aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                wl0Var.N = scrollView;
                wl0Var.show();
                fo4Var.c(false);
                break;
            case 1:
                mka.J();
                Toast.makeText(fo4Var.getContext(), qf6.M0(mka.E0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.m3((Activity) fo4Var.getContext(), false);
                break;
            default:
                fo4Var.n = true;
                try {
                    fo4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
