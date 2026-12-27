// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd6 implements gs7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ yp3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ df h;

    public /* synthetic */ yd6(LaunchActivity launchActivity, int i, yp3 yp3Var, boolean z, ArrayList arrayList, Uri uri, df dfVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = yp3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = dfVar;
    }

    @Override // gs7
    public final void run(long j) {
        df dfVar = this.h;
        String str = LaunchActivity.I1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = rw2.m("scrollToTopOnResume", true);
            if (!an.S1()) {
                q28.f(this.b).k(q28.s, new Object[0]);
            }
            if (cm3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            qx1 qx1Var = new qx1(m);
            qx1Var.X9 = true;
            ww5 O = launchActivity.O();
            yp3 yp3Var = this.c;
            ((ActionBarLayout) O).U(qx1Var, yp3Var != null || this.d, yp3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.k0(true);
        }
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
