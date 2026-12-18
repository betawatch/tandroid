// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wa9 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ za9 b;

    public wa9(za9 za9Var, String str) {
        this.b = za9Var;
        this.a = str;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        za9 za9Var = this.b;
        long j = za9Var.h;
        long j2 = za9Var.f;
        String str = this.a;
        if (i == -1) {
            if (!za9Var.n && za9Var.r) {
                i8 = ((e) za9Var).currentAccount;
                ep7.s1(i8).c4.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) za9Var).currentAccount;
            SharedPreferences sharedPreferences = ep7.s1(i2).c4;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) za9Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(i3).W.f(j2);
            if (za9Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) za9Var).currentAccount;
                    sr7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) za9Var).currentAccount;
                    t38.n(i4).N(j2);
                    i5 = ((e) za9Var).currentAccount;
                    sr7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) za9Var).currentAccount;
            t38.n(i6).c0(za9Var.f, za9Var.h, true);
            if (za9Var.s != null) {
                g48 g48Var = new g48();
                g48Var.d = j2;
                g48Var.b = true;
                int f = ny6.f("notify2_", str, sharedPreferences, 0);
                g48Var.c = f;
                if (f != 0) {
                    g48Var.a = ny6.f("notifyuntil_", str, sharedPreferences, 0);
                }
                za9Var.s.g(g48Var);
            }
        }
        za9Var.finishFragment();
    }
}
