// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ w48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof c4c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((c58) arrayList.get(i)).h = notificationsCustomSettingsActivity.n0();
                    }
                    ((c4c) view).b(notificationsCustomSettingsActivity.n0(), uo6.M0(2131748628, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof u5c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((c58) arrayList2.get(i)).f = notificationsCustomSettingsActivity.o0();
                    }
                    u5c u5cVar = (u5c) view;
                    u5cVar.c(uo6.M0(2131746662, "PopupNotification"), notificationsCustomSettingsActivity.o0(), true, u5cVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof u5c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((c58) arrayList3.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    u5c u5cVar2 = (u5c) view;
                    u5cVar2.c(uo6.M0(2131747471, "NotificationsImportance"), notificationsCustomSettingsActivity.p0(), true, u5cVar2.h);
                    break;
                }
                break;
        }
    }
}
