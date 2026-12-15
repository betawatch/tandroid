// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ vx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = view;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        View view = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = notificationsCustomSettingsActivity.J;
                if (!(view instanceof gvb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((ay7) arrayList.get(i)).h = notificationsCustomSettingsActivity.h0();
                    }
                    ((gvb) view).b(notificationsCustomSettingsActivity.h0(), ki6.M0(2131748707, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof ywb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((ay7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    ywb ywbVar = (ywb) view;
                    ywbVar.c(ki6.M0(2131746740, "PopupNotification"), notificationsCustomSettingsActivity.i0(), true, ywbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof ywb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((ay7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.j0();
                    }
                    ywb ywbVar2 = (ywb) view;
                    ywbVar2.c(ki6.M0(2131747548, "NotificationsImportance"), notificationsCustomSettingsActivity.j0(), true, ywbVar2.h);
                    break;
                }
                break;
        }
    }
}
