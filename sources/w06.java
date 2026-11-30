// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w06 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ sh5 h;

    public /* synthetic */ w06(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, sh5 sh5Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = sh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e31 b0;
        int i;
        int i2;
        byte b = this.a;
        sh5 sh5Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (tL_error != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = e31.b0(S);
                            i = R.raw.fire_on;
                            i2 = 2131743527;
                        } else {
                            b0 = e31.b0(S);
                            i = R.raw.error;
                            i2 = 2131743528;
                        }
                        ks2.v(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    ce7.s1(launchActivity.P).j4(tL_payments_uniqueStarGift.users, false);
                    ce7.s1(launchActivity.P).c4(tL_payments_uniqueStarGift.chats, false);
                    e S2 = LaunchActivity.S();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        kxa kxaVar = new kxa(launchActivity, this.d, 0L, null, null);
                        kxaVar.n2(str, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (S2 == null) {
                            kxaVar.show();
                        } else if (S2.getLastStoryViewer() == null || !S2.getLastStoryViewer().K0) {
                            S2.showDialog(kxaVar);
                        } else {
                            S2.getLastStoryViewer().u(kxaVar);
                        }
                    }
                }
                try {
                    sh5Var.run();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
            default:
                String str3 = LaunchActivity.C1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    ce7.s1(this.d).i4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.t0(new cv1(bundle));
                } else {
                    StringBuilder p = km8.p("cant import contact token. token=", str, " err=");
                    p.append(tL_error == null ? null : tL_error.text);
                    yc4.d(p.toString());
                    mqb.x(null, 2131747857, e31.b0((e) b00.g(1, launchActivity2.e0)), null);
                }
                try {
                    sh5Var.run();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
        }
    }

    public /* synthetic */ w06(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, sh5 sh5Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = sh5Var;
    }
}
