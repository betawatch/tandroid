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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vk extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                wk wkVar = (wk) this.b;
                wkVar.c.execute(new uk(wkVar, (byte) 2));
                break;
            case 1:
                ((zp) this.b).k();
                break;
            case 2:
                k10 k10Var = (k10) this.b;
                if (!isInitialStickyBroadcast()) {
                    k10Var.n(h10.b(context, intent, (e10) k10Var.w, (AudioDeviceInfo) k10Var.s, k10Var.m()));
                    break;
                }
                break;
            case 3:
                fq1 fq1Var = new fq1(this, (byte) 22);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    fq1Var.run();
                    break;
                } else {
                    ((j62) this.b).N.postDelayed(fq1Var, 1000L);
                    break;
                }
            case 4:
                ((bw3) this.b).g();
                break;
            case 5:
                if (g31.a) {
                    pj4.b("file system changed");
                }
                ff5 ff5Var = new ff5(this, (byte) 19);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ff5Var.run();
                    break;
                } else {
                    cm.g3(ff5Var, 1000L);
                    break;
                }
            case 6:
                cm.f3(new t46(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 10));
                break;
            case 7:
                a.d.post(new nd6(this, (byte) 8));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((o67) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = a4f.a(intent)) != null) {
                    ((z07) ((br4) ((na7) this.b).p.b).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((uz2) this.b).b).execute(new dq7(this, context, (byte) 15));
                break;
            case 11:
                ((hk3) this.b).c();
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
                    hzb hzbVar = (hzb) this.b;
                    zt8 zt8Var = hzbVar.f;
                    if (zt8Var == null) {
                        zt8Var = hzbVar.e;
                    }
                    if (zt8Var != null) {
                        zt8Var.a.z0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
