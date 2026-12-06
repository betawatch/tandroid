// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zx implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zx(Object obj, byte b) {
        this.a = b;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                this.b = false;
                break;
            case 1:
                if (!this.b) {
                    this.b = true;
                    ((gw1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                ww7 ww7Var = (ww7) obj;
                ww7Var.a(this.b);
                ww7Var.postDelayed(this, ww7Var.N);
                break;
        }
    }
}
