// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ kw7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, kw7 kw7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = kw7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        kw7 kw7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(kw7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(kw7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(kw7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(kw7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(kw7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.p0(kw7Var, view, true);
                break;
        }
    }

    public /* synthetic */ yv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, kw7 kw7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = kw7Var;
        this.d = view;
    }
}
