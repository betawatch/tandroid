// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu7 implements dl3, te, c09 {
    public final /* synthetic */ NotificationsCustomSettingsActivity a;

    public /* synthetic */ xu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // c09
    public final void d(iv7 iv7Var) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.x.add(0, iv7Var);
        notificationsCustomSettingsActivity.x0(true);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        SharedPreferences.Editor edit = notificationsCustomSettingsActivity.getNotificationsSettings().edit();
        int size = notificationsCustomSettingsActivity.x.size();
        for (int i2 = 0; i2 < size; i2++) {
            iv7 iv7Var = (iv7) notificationsCustomSettingsActivity.x.get(i2);
            if (notificationsCustomSettingsActivity.s == 3) {
                edit.remove("stories_" + iv7Var.d);
            } else {
                edit.remove("notify2_" + iv7Var.d).remove("custom_" + iv7Var.d);
            }
            notificationsCustomSettingsActivity.getMessagesStorage().L1(iv7Var.d, 0L);
            qub qubVar = (qub) notificationsCustomSettingsActivity.getMessagesController().W.f(iv7Var.d);
            if (qubVar != null) {
                qubVar.notify_settings = new lnc();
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
                notificationsCustomSettingsActivity.x0(true);
                notificationsCustomSettingsActivity.getNotificationCenter().k(ws7.h0, new Object[0]);
                return;
            }
            notificationsCustomSettingsActivity.getNotificationsController().g0(((iv7) arrayList.get(i3)).d, 0L, false);
            i3++;
        }
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.getClass();
        int i3 = 0;
        long j = ((vi7) arrayList.get(0)).a;
        if (notificationsCustomSettingsActivity.s != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", j);
            bundle.putBoolean("exception", true);
            d09 d09Var = new d09(bundle, notificationsCustomSettingsActivity.getResourceProvider());
            d09Var.s = new xu7(notificationsCustomSettingsActivity);
            notificationsCustomSettingsActivity.presentFragment(d09Var, true);
            return true;
        }
        ArrayList arrayList2 = notificationsCustomSettingsActivity.w;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((iv7) it.next()).d == j) {
                    it.remove();
                }
            }
        }
        ArrayList arrayList3 = notificationsCustomSettingsActivity.x;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((iv7) it2.next()).d == j) {
                    it2.remove();
                }
            }
        }
        iv7 iv7Var = new iv7();
        iv7Var.d = j;
        iv7Var.e = true;
        Boolean bool = notificationsCustomSettingsActivity.n;
        if (bool != null && bool.booleanValue()) {
            i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        iv7Var.c = i3;
        ArrayList arrayList4 = notificationsCustomSettingsActivity.x;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            notificationsCustomSettingsActivity.x = arrayList4;
        }
        arrayList4.add(iv7Var);
        notificationsCustomSettingsActivity.x0(true);
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    @Override // c09
    public final void k() {
    }
}
