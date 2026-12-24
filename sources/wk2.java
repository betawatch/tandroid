// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl2 b;

    public /* synthetic */ wk2(dl2 dl2Var, byte b) {
        this.a = b;
        this.b = dl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dl2 dl2Var = this.b;
        switch (b) {
            case 0:
                dl2Var.N.manage_stories = !r1.manage_stories;
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = dl2Var.N;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = dl2Var.N;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                break;
            case 3:
                dl2Var.c.j3.O(true);
                dl2Var.h0(true);
                break;
            default:
                String obj = dl2Var.f.getText().toString();
                String str = dl2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    dl2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        wda wdaVar = dl2Var.d;
                        dl2Var.H = obj;
                        int i = dl2Var.I;
                        dl2Var.I = i + 1;
                        wdaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        dl2Var.H = null;
                        dl2Var.d.b();
                        dl2Var.c.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
