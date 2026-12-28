// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ vf7(gj7 gj7Var, Context context, ze zeVar, rl7 rl7Var, long j, zb2 zb2Var, e eVar, a1e a1eVar) {
        this.d = gj7Var;
        this.c = context;
        this.e = zeVar;
        this.f = rl7Var;
        this.b = j;
        this.g = zb2Var;
        this.h = eVar;
        this.i = a1eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj6;
                ze zeVar = (ze) obj5;
                rl7 rl7Var = (rl7) obj4;
                zb2 zb2Var = (zb2) obj3;
                e eVar = (e) obj2;
                a1e a1eVar = (a1e) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (zb2Var != null) {
                        zb2Var.run();
                    }
                    nm.h3(new xg7((Object) gj7Var, (Object) rl7Var, (Object) context, (Object) zeVar, (Object) tL_error, (Object) eVar, (Object) a1eVar, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        nm.h3(new eg(zeVar, context));
                    }
                    ezc ezcVar = (ezc) tLObject;
                    gj7Var.f4(ezcVar, false);
                    nm.h3(new ti6((Object) rl7Var, (Object) ezcVar, this.b, (byte) 7));
                    break;
                }
            default:
                final o5b o5bVar = (o5b) obj6;
                final w7f w7fVar = (w7f) obj5;
                final String str = (String) obj4;
                final wie wieVar = (wie) obj3;
                final dwb dwbVar = (dwb) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                nm.h3(new Runnable() { // from class: d4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        u86 u86Var;
                        o5b o5bVar2 = o5b.this;
                        TLObject tLObject2 = tLObject;
                        w7f w7fVar2 = w7fVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        wie wieVar2 = wieVar;
                        dwb dwbVar2 = dwbVar;
                        String str4 = str2;
                        e R = LaunchActivity.R();
                        u41 b0 = !nm.w1(R) ? u41.b0(R) : u41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof gfd)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                w7fVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!gj7.w1(o5bVar2.a).p5()) {
                                w7fVar2.a(0L, Boolean.FALSE);
                                o5b.d0(context3, wieVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                h7b h7bVar = new h7b(context3, wieVar2, j2, 1, dwbVar2.title, new n4b(o5bVar2, zArr, str4, dwbVar2, w7fVar2, (byte) 0), 0L);
                                h7bVar.setOnDismissListener(new g4b((byte) 1, w7fVar2, zArr));
                                h7bVar.show();
                                return;
                            }
                        }
                        gfd gfdVar = (gfd) tLObject2;
                        Utilities.d.b(new m4b(o5bVar2, gfdVar, b2));
                        ezc ezcVar2 = gfdVar.updates;
                        zsc zscVar = ezcVar2.update;
                        long j3 = zscVar instanceof ltc ? -((ltc) zscVar).channel_id : 0L;
                        if (ezcVar2.updates != null) {
                            for (int i = 0; i < gfdVar.updates.updates.size(); i++) {
                                if (gfdVar.updates.updates.get(i) instanceof ltc) {
                                    j3 = -((ltc) gfdVar.updates.updates.get(i)).channel_id;
                                }
                            }
                        }
                        w7fVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, ki6.M0(2131744447, null), nm.X2(ki6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (u86Var = launchActivity.z0) != null) {
                            u86Var.c(true);
                        }
                        o5bVar2.Q(true);
                        o5bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ vf7(o5b o5bVar, w7f w7fVar, long j, String str, Context context, wie wieVar, dwb dwbVar, String str2) {
        this.d = o5bVar;
        this.e = w7fVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = wieVar;
        this.h = dwbVar;
        this.i = str2;
    }
}
