// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vq1 implements vc2 {
    public final /* synthetic */ cv1 a;

    public vq1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // vc2
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override // vc2
    public final void l() {
        cv1 cv1Var = this.a;
        cv1Var.Gc(true);
        e31.A(cv1Var, cv1Var.getMessagesController().p2(cv1Var.l6, cv1Var.c(), null), cv1Var.Ca).j();
    }

    @Override // vc2
    public final void m() {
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
        cv1Var.presentFragment(new fx8(bundle, cv1Var.Ca));
    }

    @Override // vc2
    public final void n() {
        int i;
        cv1 cv1Var = this.a;
        i = ((e) cv1Var).currentAccount;
        SharedPreferences sharedPreferences = ce7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + dr7.p(cv1Var.l6, cv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + dr7.p(cv1Var.l6, cv1Var.c(), false), z2).apply();
        if (e31.a(cv1Var)) {
            e31.S(z ? 1 : 0, cv1Var.getResourceProvider(), cv1Var).j();
        }
        cv1Var.xd(false);
    }

    @Override // vc2
    public final void p(int i) {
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

    @Override // vc2
    public final void i() {
    }
}
