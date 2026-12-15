// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y39 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ b49 b;

    public y39(b49 b49Var, String str) {
        this.b = b49Var;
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
        b49 b49Var = this.b;
        long j = b49Var.h;
        long j2 = b49Var.f;
        String str = this.a;
        if (i == -1) {
            if (!b49Var.n && b49Var.r) {
                i8 = ((e) b49Var).currentAccount;
                ij7.s1(i8).Z3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) b49Var).currentAccount;
            SharedPreferences sharedPreferences = ij7.s1(i2).Z3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) b49Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) ij7.s1(i3).T.f(j2);
            if (b49Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) b49Var).currentAccount;
                    wl7.a0(i7).I1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) b49Var).currentAccount;
                    mx7.n(i4).N(j2);
                    i5 = ((e) b49Var).currentAccount;
                    wl7.a0(i5).I1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) b49Var).currentAccount;
            mx7.n(i6).c0(b49Var.f, b49Var.h, true);
            if (b49Var.s != null) {
                zx7 zx7Var = new zx7();
                zx7Var.d = j2;
                zx7Var.b = true;
                int g = a37.g("notify2_", str, sharedPreferences, 0);
                zx7Var.c = g;
                if (g != 0) {
                    zx7Var.a = a37.g("notifyuntil_", str, sharedPreferences, 0);
                }
                b49Var.s.b(zx7Var);
            }
        }
        b49Var.finishFragment();
    }
}
