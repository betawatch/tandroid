// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx7 implements tm3, re, q39 {
    public final /* synthetic */ NotificationsCustomSettingsActivity a;

    public /* synthetic */ zx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override // tm3
    public final boolean K() {
        return false;
    }

    @Override // q39
    public final void i(ky7 ky7Var) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.x.add(0, ky7Var);
        notificationsCustomSettingsActivity.y0(true);
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.getClass();
        int i3 = 0;
        long j = ((wl7) arrayList.get(0)).a;
        if (notificationsCustomSettingsActivity.s != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", j);
            bundle.putBoolean("exception", true);
            r39 r39Var = new r39(bundle, notificationsCustomSettingsActivity.getResourceProvider());
            r39Var.s = new zx7(notificationsCustomSettingsActivity);
            notificationsCustomSettingsActivity.presentFragment(r39Var, true);
            return true;
        }
        ArrayList arrayList2 = notificationsCustomSettingsActivity.w;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((ky7) it.next()).d == j) {
                    it.remove();
                }
            }
        }
        ArrayList arrayList3 = notificationsCustomSettingsActivity.x;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((ky7) it2.next()).d == j) {
                    it2.remove();
                }
            }
        }
        ky7 ky7Var = new ky7();
        ky7Var.d = j;
        ky7Var.e = true;
        Boolean bool = notificationsCustomSettingsActivity.n;
        if (bool != null && bool.booleanValue()) {
            i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        ky7Var.c = i3;
        ArrayList arrayList4 = notificationsCustomSettingsActivity.x;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            notificationsCustomSettingsActivity.x = arrayList4;
        }
        arrayList4.add(ky7Var);
        notificationsCustomSettingsActivity.y0(true);
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        SharedPreferences.Editor edit = notificationsCustomSettingsActivity.getNotificationsSettings().edit();
        int size = notificationsCustomSettingsActivity.x.size();
        for (int i2 = 0; i2 < size; i2++) {
            ky7 ky7Var = (ky7) notificationsCustomSettingsActivity.x.get(i2);
            if (notificationsCustomSettingsActivity.s == 3) {
                edit.remove("stories_" + ky7Var.d);
            } else {
                edit.remove("notify2_" + ky7Var.d).remove("custom_" + ky7Var.d);
            }
            notificationsCustomSettingsActivity.getMessagesStorage().K1(ky7Var.d, 0L);
            yxb yxbVar = (yxb) notificationsCustomSettingsActivity.getMessagesController().W.f(ky7Var.d);
            if (yxbVar != null) {
                yxbVar.notify_settings = new iic();
            }
        }
        edit.commit();
        int size2 = notificationsCustomSettingsActivity.x.size();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = notificationsCustomSettingsActivity.x;
            if (i3 >= size2) {
                arrayList.clear();
                notificationsCustomSettingsActivity.y.clear();
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationCenter().k(yv7.h0, new Object[0]);
                return;
            }
            notificationsCustomSettingsActivity.getNotificationsController().c0(((ky7) arrayList.get(i3)).d, 0L, false);
            i3++;
        }
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    @Override // q39
    public final void k() {
    }
}
