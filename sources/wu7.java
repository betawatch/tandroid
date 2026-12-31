// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ iv7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ wu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iv7 iv7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iv7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        iv7 iv7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.w0(iv7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.m0(iv7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.s0(iv7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.t0(iv7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.m0(iv7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.w0(iv7Var, view, true);
                break;
        }
    }

    public /* synthetic */ wu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iv7 iv7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iv7Var;
        this.d = view;
    }
}
