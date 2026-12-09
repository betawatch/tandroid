// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x66 implements gl7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ bm3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ de h;

    public /* synthetic */ x66(LaunchActivity launchActivity, int i, bm3 bm3Var, boolean z, ArrayList arrayList, Uri uri, de deVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = bm3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = deVar;
    }

    @Override // gl7
    public final void run(long j) {
        de deVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle k = lu2.k("scrollToTopOnResume", true);
            if (!bm.R1()) {
                dv7.f(this.b).k(dv7.s, new Object[0]);
            }
            if (gi3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            kw1 kw1Var = new kw1(k);
            kw1Var.Q9 = true;
            jq5 N = launchActivity.N();
            bm3 bm3Var = this.c;
            ((ActionBarLayout) N).U(kw1Var, bm3Var != null || this.d, bm3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.X = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.j0(true);
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
