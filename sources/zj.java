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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                ((yo) this.b).k();
                break;
            case 2:
                uz uzVar = (uz) this.b;
                if (!isInitialStickyBroadcast()) {
                    uzVar.k(rz.b(context, intent, (nz) uzVar.w, (AudioDeviceInfo) uzVar.s, uzVar.j()));
                    break;
                }
                break;
            case 3:
                io1 io1Var = new io1(this, (byte) 21);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    io1Var.run();
                    break;
                } else {
                    ((z32) this.b).r.postDelayed(io1Var, 1000L);
                    break;
                }
            case 4:
                ((vq3) this.b).g();
                break;
            case 5:
                if (g11.a) {
                    yc4.b("file system changed");
                }
                ib5 ib5Var = new ib5(this, (byte) 10);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ib5Var.run();
                    break;
                } else {
                    gl.e3(ib5Var, 1000L);
                    break;
                }
            case 6:
                gl.d3(new lt5((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 11));
                break;
            case 7:
                a.d.post(new gb6(this, (byte) 1));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((sv6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = oke.a(intent)) != null) {
                    ((bq6) ((hk4) ((uz6) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((hw2) this.b).b).execute(new aa7(this, context, (byte) 28));
                break;
            case 11:
                ((hf3) this.b).c();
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
                    ojb ojbVar = (ojb) this.b;
                    og8 og8Var = ojbVar.f;
                    if (og8Var == null) {
                        og8Var = ojbVar.e;
                    }
                    if (og8Var != null) {
                        og8Var.a.G0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
