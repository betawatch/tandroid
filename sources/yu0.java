// default package

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yu0 implements fq7, sh0, ez0 {
    public static void l(int i, long j) {
        igb igbVar;
        x8d c2 = rd7.w1(i).c2(j);
        if (c2 == null || (igbVar = c2.bot_info) == null) {
            return;
        }
        String str = igbVar.privacy_policy_url;
        if (str == null && str == null) {
            ArrayList<fgb> arrayList = igbVar.commands;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = md6.M0(2131753053, null);
                    break;
                }
                fgb fgbVar = arrayList.get(i2);
                i2++;
                if ("privacy".equals(fgbVar.command)) {
                    break;
                }
            }
        }
        if (str != null) {
            i4h.u(a.b, str);
            return;
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        if (!(T instanceof ku1) || ((ku1) T).a() != j) {
            T.presentFragment(ku1.ra(j));
        }
        pm.i3(new sn0(i, j, (byte) 1), 150L);
    }
}
