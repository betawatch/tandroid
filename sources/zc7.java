// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zc7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ zc7(gg7 gg7Var, Context context, bf bfVar, qi7 qi7Var, long j, sa2 sa2Var, e eVar, yce yceVar) {
        this.d = gg7Var;
        this.c = context;
        this.e = bfVar;
        this.f = qi7Var;
        this.b = j;
        this.g = sa2Var;
        this.h = eVar;
        this.i = yceVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj6;
                bf bfVar = (bf) obj5;
                qi7 qi7Var = (qi7) obj4;
                sa2 sa2Var = (sa2) obj3;
                e eVar = (e) obj2;
                yce yceVar = (yce) obj;
                Context context = this.c;
                if (jxbVar != null) {
                    if (sa2Var != null) {
                        sa2Var.run();
                    }
                    pm.h3(new yd7((Object) gg7Var, (Object) qi7Var, (Object) context, (Object) bfVar, (Object) jxbVar, (Object) eVar, (Object) yceVar, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        pm.h3(new gg(bfVar, context));
                    }
                    g8d g8dVar = (g8d) tLObject;
                    gg7Var.d4(g8dVar, false);
                    pm.h3(new ag6((Object) qi7Var, (Object) g8dVar, this.b, (byte) 6));
                    break;
                }
            default:
                final l0b l0bVar = (l0b) obj6;
                final rjf rjfVar = (rjf) obj5;
                final String str = (String) obj4;
                final wue wueVar = (wue) obj3;
                final bsb bsbVar = (bsb) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                pm.h3(new Runnable() { // from class: hza
                    @Override // java.lang.Runnable
                    public final void run() {
                        m56 m56Var;
                        l0b l0bVar2 = l0b.this;
                        TLObject tLObject2 = tLObject;
                        rjf rjfVar2 = rjfVar;
                        long j2 = j;
                        String str3 = str;
                        jxb jxbVar2 = jxbVar;
                        Context context3 = context2;
                        wue wueVar2 = wueVar;
                        bsb bsbVar2 = bsbVar;
                        String str4 = str2;
                        e R = LaunchActivity.R();
                        j41 b0 = !pm.w1(R) ? j41.b0(R) : j41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof pqd)) {
                            if (jxbVar2 == null || !"BALANCE_TOO_LOW".equals(jxbVar2.text)) {
                                rjfVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, jxbVar2 != null ? jxbVar2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!gg7.w1(l0bVar2.a).n5()) {
                                rjfVar2.a(0L, Boolean.FALSE);
                                l0b.d0(context3, wueVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                c2b c2bVar = new c2b(context3, wueVar2, j2, 1, bsbVar2.title, new iza(l0bVar2, zArr, str4, bsbVar2, rjfVar2, (byte) 0), 0L);
                                c2bVar.setOnDismissListener(new wya((byte) 1, rjfVar2, zArr));
                                c2bVar.show();
                                return;
                            }
                        }
                        pqd pqdVar = (pqd) tLObject2;
                        Utilities.d.b(new bza(l0bVar2, pqdVar, b2));
                        g8d g8dVar2 = pqdVar.updates;
                        a2d a2dVar = g8dVar2.update;
                        long j3 = a2dVar instanceof m2d ? -((m2d) a2dVar).channel_id : 0L;
                        if (g8dVar2.updates != null) {
                            for (int i = 0; i < pqdVar.updates.updates.size(); i++) {
                                if (pqdVar.updates.updates.get(i) instanceof m2d) {
                                    j3 = -((m2d) pqdVar.updates.updates.get(i)).channel_id;
                                }
                            }
                        }
                        rjfVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, rf6.M0(2131744412, null), pm.X2(rf6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (m56Var = launchActivity.z0) != null) {
                            m56Var.c(true);
                        }
                        l0bVar2.Q(true);
                        l0bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ zc7(l0b l0bVar, rjf rjfVar, long j, String str, Context context, wue wueVar, bsb bsbVar, String str2) {
        this.d = l0bVar;
        this.e = rjfVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = wueVar;
        this.h = bsbVar;
        this.i = str2;
    }
}
