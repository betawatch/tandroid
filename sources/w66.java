// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w66 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ n86 h;

    public /* synthetic */ w66(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, n86 n86Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = n86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j41 b0;
        int i;
        int i2;
        byte b = this.a;
        n86 n86Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                if (tL_error != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = j41.b0(T);
                            i = R.raw.fire_on;
                            i2 = 2131743357;
                        } else {
                            b0 = j41.b0(T);
                            i = R.raw.error;
                            i2 = 2131743358;
                        }
                        xu2.u(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    pk7.u1(launchActivity.P).m4(tL_payments_uniqueStarGift.users, false);
                    pk7.u1(launchActivity.P).f4(tL_payments_uniqueStarGift.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        o6b o6bVar = new o6b(launchActivity, this.d, 0L, null, null);
                        o6bVar.m2(str, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 == null) {
                            o6bVar.show();
                        } else if (T2.getLastStoryViewer() == null || !T2.getLastStoryViewer().K0) {
                            T2.showDialog(o6bVar);
                        } else {
                            T2.getLastStoryViewer().t(o6bVar);
                        }
                    }
                }
                try {
                    n86Var.run();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            default:
                String str3 = LaunchActivity.G1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    pk7.u1(this.d).l4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.u0(new zv1(bundle));
                } else {
                    StringBuilder p = vu8.p("cant import contact token. token=", str, " err=");
                    p.append(tL_error == null ? null : tL_error.text);
                    zf4.d(p.toString());
                    m0c.x(null, 2131747731, j41.b0((e) o40.h(1, launchActivity2.e0)), null);
                }
                try {
                    n86Var.run();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
        }
    }

    public /* synthetic */ w66(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, n86 n86Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = n86Var;
    }
}
