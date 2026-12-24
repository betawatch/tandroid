// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ pc6 h;

    public /* synthetic */ yc6(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, pc6 pc6Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = pc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d61 b0;
        int i;
        int i2;
        byte b = this.a;
        pc6 pc6Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.J1;
                if (tL_error != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = d61.b0(T);
                            i = R.raw.fire_on;
                            i2 = 2131743326;
                        } else {
                            b0 = d61.b0(T);
                            i = R.raw.error;
                            i2 = 2131743327;
                        }
                        ax2.v(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    pq7.v1(launchActivity.S).o4(tL_payments_uniqueStarGift.users, false);
                    pq7.v1(launchActivity.S).h4(tL_payments_uniqueStarGift.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        meb mebVar = new meb(launchActivity, this.d, 0L, null, null);
                        mebVar.m2(str, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 == null) {
                            mebVar.show();
                        } else if (T2.getLastStoryViewer() == null || !T2.getLastStoryViewer().N0) {
                            T2.showDialog(mebVar);
                        } else {
                            T2.getLastStoryViewer().t(mebVar);
                        }
                    }
                }
                try {
                    pc6Var.run();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
                break;
            default:
                String str3 = LaunchActivity.J1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    pq7.v1(this.d).n4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.u0(new yx1(bundle));
                } else {
                    StringBuilder p = j19.p("cant import contact token. token=", str, " err=");
                    p.append(tL_error == null ? null : tL_error.text);
                    tk4.d(p.toString());
                    xyb.v(null, 2131747700, d61.b0((e) y50.g(1, launchActivity2.h0)), null);
                }
                try {
                    pc6Var.run();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
        }
    }

    public /* synthetic */ yc6(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, pc6 pc6Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = pc6Var;
    }
}
