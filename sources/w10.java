// default package

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ s87 c;

    public /* synthetic */ w10(f30 f30Var, s87 s87Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                tg7 tg7Var = f30Var.l2;
                if (tg7Var != null) {
                    TLRPC.Document a = tg7Var.a();
                    tg7Var.c.remove(s87Var);
                    if (tg7Var.a() != a) {
                        tg7Var.e();
                    }
                    if (!f30Var.l2.c.isEmpty()) {
                        ds7.f(f30Var.a).k(ds7.V3, f30Var.l2);
                        break;
                    } else {
                        MediaController.y().k();
                        f30Var.dismiss();
                        break;
                    }
                }
                break;
            default:
                LaunchActivity launchActivity = f30Var.v2;
                int i = xgc.t0;
                int i2 = f30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = s87.B0(s87Var.k);
                if (uh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (uh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = yg7.s1(f30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", s87Var.e1());
                ds7.f(f30Var.a).k(4, new Object[0]);
                launchActivity.u0(new bw1(bundle), false, false);
                f30Var.dismiss();
                break;
        }
    }
}
