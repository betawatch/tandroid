// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vq1 implements wc2 {
    public final /* synthetic */ cv1 a;

    public vq1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // wc2
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override // wc2
    public final void m() {
        cv1 cv1Var = this.a;
        cv1Var.Gc(true);
        e31.A(cv1Var, cv1Var.getMessagesController().p2(cv1Var.l6, cv1Var.c(), null), cv1Var.Da).j();
    }

    @Override // wc2
    public final void n() {
        cv1 cv1Var = this.a;
        if (cv1Var.l6 == 0 || cv1Var.g4 == 3) {
            return;
        }
        if (cv1Var.f != null) {
            cv1Var.getMessagesController().i4(cv1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", cv1Var.l6);
        if (cv1Var.c() != 0) {
            bundle.putLong("topic_id", cv1Var.c());
        }
        cv1Var.presentFragment(new oy8(bundle, cv1Var.Da));
    }

    @Override // wc2
    public final void q() {
        int i;
        cv1 cv1Var = this.a;
        i = ((e) cv1Var).currentAccount;
        SharedPreferences sharedPreferences = ef7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + ls7.p(cv1Var.l6, cv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + ls7.p(cv1Var.l6, cv1Var.c(), false), z2).apply();
        if (e31.a(cv1Var)) {
            e31.S(z ? 1 : 0, cv1Var.getResourceProvider(), cv1Var).j();
        }
        cv1Var.xd(false);
    }

    @Override // wc2
    public final void r(int i) {
        cv1 cv1Var = this.a;
        if (i != 0) {
            cv1Var.getNotificationsController().H(cv1Var.l6, i, cv1Var.c());
            if (e31.a(cv1Var)) {
                e31.z(cv1Var, 5, i, cv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (cv1Var.getMessagesController().p2(cv1Var.l6, cv1Var.c(), null)) {
            cv1Var.Gc(true);
        }
        if (e31.a(cv1Var)) {
            e31.z(cv1Var, 4, i, cv1Var.getResourceProvider()).j();
        }
    }

    @Override // wc2
    public final void l() {
    }
}
