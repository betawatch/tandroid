// default package

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class wt0 implements hq7, ag0, ey0 {
    public static void l(int i, long j) {
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull Y1 = ef7.s1(i).Y1(j);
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
                    str = xd6.M0(2131753083, null);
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
            n01.u(a.b, str);
            return;
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        if (!(S instanceof cv1) || ((cv1) S).a() != j) {
            S.presentFragment(cv1.fa(j));
        }
        hl.e3(new am0(i, j, (byte) 1), 150L);
    }
}
