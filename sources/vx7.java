// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vx7 implements re2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dy7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ NotificationsCustomSettingsActivity h;

    public vx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, dy7 dy7Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = dy7Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void a() {
        cva cvaVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        dy7 dy7Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(dy7Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(dy7Var.d));
        }
        arrayList2.remove(dy7Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.r0(true);
            notificationsCustomSettingsActivity.f0();
        } else {
            notificationsCustomSettingsActivity.r0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        cvaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        cvaVar.x(true);
    }

    public final void b() {
        cva cvaVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        dy7 dy7Var = this.c;
        sb.append(dy7Var.d);
        dy7Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + dy7Var.d, 0);
        dy7Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + dy7Var.d, -1);
            if (i2 != -1) {
                dy7Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(dy7Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(dy7Var.d), dy7Var);
            notificationsCustomSettingsActivity.r0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        cvaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        cvaVar.x(true);
    }

    @Override // re2
    public final void k() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null));
        m41.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null), null).j();
        b();
    }

    @Override // re2
    public final void l() {
        long j = this.a;
        if (j != 0) {
            f49 f49Var = new f49(e37.k(j, "dialog_id"), null);
            f49Var.s = new xl4(this, (byte) 23);
            this.h.presentFragment(f49Var);
        }
    }

    @Override // re2
    public final void p() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = qx7.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = mj7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + p, z2).apply();
        if (m41.a(notificationsCustomSettingsActivity)) {
            m41.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override // re2
    public final void t(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null)) {
                k();
            }
            if (m41.a(notificationsCustomSettingsActivity)) {
                m41.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (m41.a(notificationsCustomSettingsActivity)) {
                m41.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    @Override // re2
    public final void dismiss() {
    }

    @Override // re2
    public final void j() {
    }
}
