// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7b b;

    public /* synthetic */ y6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.D0(!DictationAsr.M());
                a7bVar.r0();
                break;
            default:
                Activity parentActivity = a7bVar.getParentActivity();
                bqd resourceProvider = a7bVar.getResourceProvider();
                int i = fqd.H6;
                t1 t1Var = new t1((byte) 10, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new v6b(i, resourceProvider, parentActivity), hyg.t(-1, q28.E1, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = fqd.d5;
                textView.setTextColor(fqd.u0(i2, resourceProvider));
                textView.setTypeface(an.o());
                textView.setGravity(1);
                textView.setText(oo6.M0(2131744739, null));
                t1Var.addView(textView, hyg.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(fqd.u0(fqd.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(oo6.M0(2131744740, null));
                t1Var.addView(textView2, hyg.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = fqd.u0(i2, resourceProvider);
                t1Var.addView(r5h.a(parentActivity, resourceProvider, R.drawable.speech_privacy_lock, u0, oo6.M0(2131744750, null), oo6.M0(2131744749, null)), hyg.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(r5h.a(parentActivity, resourceProvider, R.drawable.speech_privacy_cube, u0, oo6.M0(2131744746, null), oo6.M0(2131744745, null)), hyg.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(r5h.a(parentActivity, resourceProvider, R.drawable.speech_privacy_download, u0, oo6.M0(2131744748, null), oo6.M0(2131744747, null)), hyg.t(-1, -2, 7, 32, 0, 32, 16));
                y71 y71Var = new y71(resourceProvider, parentActivity, true);
                y71Var.setRoundRadius(24);
                y71Var.i(hdb.k2(oo6.M0(2131743337, null)), false, true);
                y71Var.setOnClickListener(new g5(r1, (byte) 3));
                t1Var.addView(y71Var, hyg.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, hyg.e(-1, -2, 1));
                d01 j = g09.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                d01[] d01VarArr = {j};
                j.G(fqd.b5);
                break;
        }
    }
}
