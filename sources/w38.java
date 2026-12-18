// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ w38(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                ArrayList arrayList = notificationsCustomSettingsActivity.M;
                if (!(view instanceof h3c)) {
                    notificationsCustomSettingsActivity.x0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((b48) arrayList.get(i)).h = notificationsCustomSettingsActivity.n0();
                    }
                    ((h3c) view).b(notificationsCustomSettingsActivity.n0(), on6.M0(2131748671, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof z4c)) {
                    notificationsCustomSettingsActivity.x0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((b48) arrayList2.get(i)).f = notificationsCustomSettingsActivity.o0();
                    }
                    z4c z4cVar = (z4c) view;
                    z4cVar.c(on6.M0(2131746704, "PopupNotification"), notificationsCustomSettingsActivity.o0(), true, z4cVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof z4c)) {
                    notificationsCustomSettingsActivity.x0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((b48) arrayList3.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    z4c z4cVar2 = (z4c) view;
                    z4cVar2.c(on6.M0(2131747512, "NotificationsImportance"), notificationsCustomSettingsActivity.p0(), true, z4cVar2.h);
                    break;
                }
                break;
        }
    }
}
