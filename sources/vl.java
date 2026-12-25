// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.media.AudioDeviceInfo;
import android.view.KeyEvent;
import j$.util.Objects;
import java.util.concurrent.Executor;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vl extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        byte b = 16;
        switch (this.a) {
            case 0:
                wl wlVar = (wl) this.b;
                wlVar.c.execute(new ul(wlVar, (byte) 2));
                break;
            case 1:
                ((zq) this.b).k();
                break;
            case 2:
                k20 k20Var = (k20) this.b;
                if (!isInitialStickyBroadcast()) {
                    k20Var.p(h20.b(context, intent, (e20) k20Var.w, (AudioDeviceInfo) k20Var.s, k20Var.o()));
                    break;
                }
                break;
            case 3:
                xq1 xq1Var = new xq1(this, (byte) 25);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    xq1Var.run();
                    break;
                } else {
                    ((e72) this.b).N.postDelayed(xq1Var, 1000L);
                    break;
                }
            case 4:
                ((gx3) this.b).g();
                break;
            case 5:
                if (e41.a) {
                    rk4.b("file system changed");
                }
                w85 w85Var = new w85(this, (byte) 27);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    w85Var.run();
                    break;
                } else {
                    cn.h3(w85Var, 1000L);
                    break;
                }
            case 6:
                cn.g3(new h56((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 12));
                break;
            case 7:
                a.d.post(new q46(this, b));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((k77) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = j5f.a(intent)) != null) {
                    ((w17) ((sp4) ((lb7) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((u03) this.b).b).execute(new wq7(this, context, b));
                break;
            case 11:
                ((kl3) this.b).c();
                break;
            case 12:
                try {
                    ((IntentSender) this.b).sendIntent(context, 0, null, null, null);
                    break;
                } catch (IntentSender.SendIntentException unused) {
                    return;
                }
            default:
                if ("org.telegram.utils.pip.ACTION".equals(intent.getAction())) {
                    c0c c0cVar = (c0c) this.b;
                    lu8 lu8Var = c0cVar.f;
                    if (lu8Var == null) {
                        lu8Var = c0cVar.e;
                    }
                    if (lu8Var != null) {
                        lu8Var.a.F0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
