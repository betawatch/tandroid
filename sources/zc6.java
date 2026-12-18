// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc6 implements mr7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ bp3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ ee h;

    public /* synthetic */ zc6(LaunchActivity launchActivity, int i, bp3 bp3Var, boolean z, ArrayList arrayList, Uri uri, ee eeVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = bp3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = eeVar;
    }

    @Override // mr7
    public final void run(long j) {
        ee eeVar = this.h;
        String str = LaunchActivity.G1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = xv2.m("scrollToTopOnResume", true);
            if (!cm.R1()) {
                v18.f(this.b).k(v18.s, new Object[0]);
            }
            if (gl3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            zw1 zw1Var = new zw1(m);
            zw1Var.U9 = true;
            aw5 N = launchActivity.N();
            bp3 bp3Var = this.c;
            ((ActionBarLayout) N).T(zw1Var, bp3Var != null || this.d, bp3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.j0(true);
        }
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
