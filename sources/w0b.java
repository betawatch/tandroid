// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class w0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ w0b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.a2();
                break;
            case 1:
                c3bVar.onBackPressed();
                break;
            case 2:
                n41 Q = c3bVar.U0().Q(R.raw.timer_toast, 24, ki6.M0(2131749637, null));
                b2b.a(Q);
                Q.j();
                break;
            case 3:
                Bundle bundle = new Bundle();
                long j = c3bVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == b6f.h(c3bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                c3b.h2(new ProfileActivity(bundle, null));
                break;
            default:
                new up2(c3bVar.getContext()).show();
                break;
        }
    }
}
