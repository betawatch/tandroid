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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                    k20Var.o(h20.b(context, intent, (e20) k20Var.w, (AudioDeviceInfo) k20Var.s, k20Var.n()));
                    break;
                }
                break;
            case 3:
                zq1 zq1Var = new zq1(this, (byte) 24);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    zq1Var.run();
                    break;
                } else {
                    ((g72) this.b).N.postDelayed(zq1Var, 1000L);
                    break;
                }
            case 4:
                ((ix3) this.b).g();
                break;
            case 5:
                if (g41.a) {
                    tk4.b("file system changed");
                }
                rb5 rb5Var = new rb5(this, (byte) 25);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    rb5Var.run();
                    break;
                } else {
                    cn.h3(rb5Var, 1000L);
                    break;
                }
            case 6:
                cn.g3(new k56((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 12));
                break;
            case 7:
                a.d.post(new u46(this, (byte) 14));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((z77) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = n6f.a(intent)) != null) {
                    ((k27) ((up4) ((ac7) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((w03) this.b).b).execute(new ar7(this, context, (byte) 17));
                break;
            case 11:
                ((ml3) this.b).c();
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
                    j1c j1cVar = (j1c) this.b;
                    lv8 lv8Var = j1cVar.f;
                    if (lv8Var == null) {
                        lv8Var = j1cVar.e;
                    }
                    if (lv8Var != null) {
                        lv8Var.a.F0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
