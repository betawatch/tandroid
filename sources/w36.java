// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class w36 implements ml3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLRPC.User c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;

    public /* synthetic */ w36(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override // ml3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ml3
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                long j = ((oj7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = ah7.s1(i3).q1(user);
                dda.B(i3).o0(ah7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle k = zt2.k("scrollToTopOnResume", true);
                if (vh3.B(j)) {
                    k.putInt("enc_id", (int) (j & 4294967295L));
                } else if (vh3.D(j)) {
                    k.putLong("user_id", j);
                } else {
                    k.putLong("chat_id", -j);
                }
                if (ah7.s1(i3).C(k, sl3Var, null, null)) {
                    es7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new cw1(k), true, false);
                    break;
                }
                break;
            default:
                String str3 = LaunchActivity.C1;
                long j2 = ((oj7) arrayList.get(0)).a;
                Bundle k2 = zt2.k("scrollToTopOnResume", true);
                if (vh3.B(j2)) {
                    k2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (vh3.D(j2)) {
                    k2.putLong("user_id", j2);
                } else {
                    k2.putLong("chat_id", -j2);
                }
                k2.putString("attach_bot", mhc.p(user));
                if (str != null) {
                    k2.putString("attach_bot_start_command", str);
                }
                if (ah7.s1(i3).C(k2, sl3Var, null, null)) {
                    es7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new cw1(k2), true, false);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ml3
    public final boolean t(sl3 sl3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ w36(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
