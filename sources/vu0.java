// default package

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class vu0 implements as7, yg0, cz0 {
    public static void l(int i, long j) {
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull Y1 = ah7.s1(i).Y1(j);
        if (Y1 == null || (botInfo = Y1.bot_info) == null) {
            return;
        }
        String str = botInfo.privacy_policy_url;
        if (str == null && str == null) {
            ArrayList<TLRPC.BotCommand> arrayList = botInfo.commands;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = qf6.M0(2131753083, null);
                    break;
                }
                TLRPC.BotCommand botCommand = arrayList.get(i2);
                i2++;
                if ("privacy".equals(botCommand.command)) {
                    break;
                }
            }
        }
        if (str != null) {
            l11.u(a.b, str);
            return;
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        if (!(S instanceof cw1) || ((cw1) S).a() != j) {
            S.presentFragment(cw1.ga(j));
        }
        pl.f3(new ym0(i, j, (byte) 1), 150L);
    }
}
