// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ ky7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, ky7 ky7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = ky7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        ky7 ky7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(ky7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.n0(ky7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.t0(ky7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.u0(ky7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.n0(ky7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.x0(ky7Var, view, true);
                break;
        }
    }

    public /* synthetic */ yx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, ky7 ky7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = ky7Var;
        this.d = view;
    }
}
