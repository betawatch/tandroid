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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zj extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zj(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                ak akVar = (ak) this.b;
                akVar.c.execute(new yj(akVar, (byte) 2));
                break;
            case 1:
                ((xo) this.b).k();
                break;
            case 2:
                g00 g00Var = (g00) this.b;
                if (!isInitialStickyBroadcast()) {
                    g00Var.n(d00.b(context, intent, (a00) g00Var.w, (AudioDeviceInfo) g00Var.s, g00Var.m()));
                    break;
                }
                break;
            case 3:
                no1 no1Var = new no1(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    no1Var.run();
                    break;
                } else {
                    ((p42) this.b).K.postDelayed(no1Var, 1000L);
                    break;
                }
            case 4:
                ((tr3) this.b).g();
                break;
            case 5:
                if (r11.a) {
                    ae4.b("file system changed");
                }
                kc5 kc5Var = new kc5(this, (byte) 13);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    kc5Var.run();
                    break;
                } else {
                    gl.e3(kc5Var, 1000L);
                    break;
                }
            case 6:
                gl.d3(new vv5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 10));
                break;
            case 7:
                a.d.post(new ac6(this, (byte) 4));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((tx6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = une.a(intent)) != null) {
                    ((cs6) ((uh4) ((u17) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((cx2) this.b).b).execute(new dc7(this, context, (byte) 28));
                break;
            case 11:
                ((dg3) this.b).c();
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
                    amb ambVar = (amb) this.b;
                    aj8 aj8Var = ambVar.f;
                    if (aj8Var == null) {
                        aj8Var = ambVar.e;
                    }
                    if (aj8Var != null) {
                        aj8Var.a.D0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
