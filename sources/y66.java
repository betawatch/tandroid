// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y66 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ j66 h;

    public /* synthetic */ y66(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, j66 j66Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = j66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u41 b0;
        int i;
        int i2;
        byte b = this.a;
        j66 j66Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (tL_error != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = u41.b0(T);
                            i = R.raw.fire_on;
                            i2 = 2131743329;
                        } else {
                            b0 = u41.b0(T);
                            i = R.raw.error;
                            i2 = 2131743330;
                        }
                        du2.v(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof jgd) {
                    jgd jgdVar = (jgd) tLObject;
                    LaunchActivity launchActivity = this.b;
                    gj7.w1(launchActivity.S).q4(jgdVar.users, false);
                    gj7.w1(launchActivity.S).j4(jgdVar.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = jgdVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        c3b c3bVar = new c3b(launchActivity, this.d, 0L, null, null);
                        c3bVar.n2(str, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 == null) {
                            c3bVar.show();
                        } else if (T2.getLastStoryViewer() == null || !T2.getLastStoryViewer().N0) {
                            T2.showDialog(c3bVar);
                        } else {
                            T2.getLastStoryViewer().t(c3bVar);
                        }
                    }
                }
                try {
                    j66Var.run();
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
                break;
            default:
                String str3 = LaunchActivity.I1;
                boolean z = tLObject instanceof qzc;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    qzc qzcVar = (qzc) tLObject;
                    gj7.w1(this.d).p4(qzcVar, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qzcVar.id);
                    launchActivity2.u0(new yv1(bundle));
                } else {
                    StringBuilder p = vs8.p("cant import contact token. token=", str, " err=");
                    p.append(tL_error == null ? null : tL_error.text);
                    tg4.d(p.toString());
                    emb.w(null, 2131747703, u41.b0((e) h50.g(1, launchActivity2.h0)), null);
                }
                try {
                    j66Var.run();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
        }
    }

    public /* synthetic */ y66(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, j66 j66Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = j66Var;
    }
}
