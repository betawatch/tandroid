// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ybb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    public /* synthetic */ ybb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.a2();
                break;
            case 1:
                gebVar.onBackPressed();
                break;
            case 2:
                q51 Q = gebVar.U0().Q(R.raw.timer_toast, 24, qo6.M0(2131749637, null));
                fdb.a(Q);
                Q.j();
                break;
            case 3:
                Bundle bundle = new Bundle();
                long j = gebVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == mfe.h(gebVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                geb.h2(new ProfileActivity(bundle, null));
                break;
            default:
                new zp5(gebVar.getContext()).show();
                break;
        }
    }
}
