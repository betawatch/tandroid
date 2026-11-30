// default package

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;
    public final /* synthetic */ a77 c;

    public /* synthetic */ y00(i20 i20Var, a77 a77Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = a77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a77 a77Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                ze7 ze7Var = i20Var.p2;
                if (ze7Var != null) {
                    TLRPC.Document a = ze7Var.a();
                    ze7Var.c.remove(a77Var);
                    if (ze7Var.a() != a) {
                        ze7Var.e();
                    }
                    if (!i20Var.p2.c.isEmpty()) {
                        lq7.f(i20Var.a).k(lq7.V3, i20Var.p2);
                        break;
                    } else {
                        MediaController.z().k();
                        i20Var.dismiss();
                        break;
                    }
                }
                break;
            default:
                LaunchActivity launchActivity = i20Var.z2;
                int i = wec.t0;
                int i2 = i20Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = a77.B0(a77Var.k);
                if (ig3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (ig3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = ef7.s1(i20Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", a77Var.e1());
                lq7.f(i20Var.a).k(4, new Object[0]);
                launchActivity.u0(new cv1(bundle), false, false);
                i20Var.dismiss();
                break;
        }
    }
}
