// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ zab(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.a2();
                break;
            case 1:
                hdbVar.onBackPressed();
                break;
            case 2:
                p51 Q = hdbVar.U0().Q(R.raw.timer_toast, 24, oo6.M0(2131749637, null));
                gcb.a(Q);
                Q.j();
                break;
            case 3:
                Bundle bundle = new Bundle();
                long j = hdbVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == aee.h(hdbVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                hdb.h2(new ProfileActivity(bundle, null));
                break;
            default:
                new xp5(hdbVar.getContext()).show();
                break;
        }
    }
}
