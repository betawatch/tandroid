// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi2 b;

    public /* synthetic */ vh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                bi2Var.K.manage_stories = !r1.manage_stories;
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = bi2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = bi2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                break;
            case 3:
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                break;
            default:
                String obj = bi2Var.f.getText().toString();
                String str = bi2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    bi2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        b1a b1aVar = bi2Var.d;
                        bi2Var.E = obj;
                        int i = bi2Var.F;
                        bi2Var.F = i + 1;
                        b1aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        bi2Var.E = null;
                        bi2Var.d.b();
                        bi2Var.c.g3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
