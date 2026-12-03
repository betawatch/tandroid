// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci2 b;

    public /* synthetic */ wh2(ci2 ci2Var, byte b) {
        this.a = b;
        this.b = ci2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ci2 ci2Var = this.b;
        switch (b) {
            case 0:
                ci2Var.K.manage_stories = !r1.manage_stories;
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = ci2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = ci2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                break;
            case 3:
                ci2Var.c.g3.O(true);
                ci2Var.a0(true);
                break;
            default:
                String obj = ci2Var.f.getText().toString();
                String str = ci2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    ci2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        c1a c1aVar = ci2Var.d;
                        ci2Var.E = obj;
                        int i = ci2Var.F;
                        ci2Var.F = i + 1;
                        c1aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        ci2Var.E = null;
                        ci2Var.d.b();
                        ci2Var.c.g3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
