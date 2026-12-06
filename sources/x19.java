// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x19 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ a29 b;

    public x19(a29 a29Var, String str) {
        this.b = a29Var;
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
        a29 a29Var = this.b;
        long j = a29Var.h;
        long j2 = a29Var.f;
        String str = this.a;
        if (i == -1) {
            if (!a29Var.n && a29Var.r) {
                i8 = ((e) a29Var).currentAccount;
                qh7.s1(i8).Z3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) a29Var).currentAccount;
            SharedPreferences sharedPreferences = qh7.s1(i2).Z3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) a29Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) qh7.s1(i3).T.f(j2);
            if (a29Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) a29Var).currentAccount;
                    gk7.a0(i7).H1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) a29Var).currentAccount;
                    xv7.n(i4).N(j2);
                    i5 = ((e) a29Var).currentAccount;
                    gk7.a0(i5).H1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) a29Var).currentAccount;
            xv7.n(i6).c0(a29Var.f, a29Var.h, true);
            if (a29Var.s != null) {
                kw7 kw7Var = new kw7();
                kw7Var.d = j2;
                kw7Var.b = true;
                int g = ez6.g("notify2_", str, sharedPreferences, 0);
                kw7Var.c = g;
                if (g != 0) {
                    kw7Var.a = ez6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                a29Var.s.g(kw7Var);
            }
        }
        a29Var.finishFragment();
    }
}
