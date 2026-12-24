// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ iz7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ wy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iz7 iz7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iz7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        iz7 iz7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(iz7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(iz7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(iz7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(iz7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(iz7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.q0(iz7Var, view, true);
                break;
        }
    }

    public /* synthetic */ wy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iz7 iz7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iz7Var;
        this.d = view;
    }
}
