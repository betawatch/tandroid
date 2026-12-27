// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ym7(kq7 kq7Var, Context context, df dfVar, us7 us7Var, long j, ce2 ce2Var, e eVar, c9d c9dVar) {
        this.d = kq7Var;
        this.c = context;
        this.e = dfVar;
        this.f = us7Var;
        this.b = j;
        this.g = ce2Var;
        this.h = eVar;
        this.i = c9dVar;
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
                kq7 kq7Var = (kq7) obj6;
                df dfVar = (df) obj5;
                us7 us7Var = (us7) obj4;
                ce2 ce2Var = (ce2) obj3;
                e eVar = (e) obj2;
                c9d c9dVar = (c9d) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (ce2Var != null) {
                        ce2Var.run();
                    }
                    an.h3(new bo7((Object) kq7Var, (Object) us7Var, (Object) context, (Object) dfVar, (Object) tL_error, (Object) eVar, (Object) c9dVar, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        an.h3(new rf(dfVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7Var.f4(updates, false);
                    an.h3(new zo6((Object) us7Var, (Object) updates, this.b, (byte) 7));
                    break;
                }
            default:
                final sgb sgbVar = (sgb) obj6;
                final jhe jheVar = (jhe) obj5;
                final String str = (String) obj4;
                final krd krdVar = (krd) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                an.h3(new Runnable() { // from class: ifb
                    @Override // java.lang.Runnable
                    public final void run() {
                        ve6 ve6Var;
                        sgb sgbVar2 = sgb.this;
                        TLObject tLObject2 = tLObject;
                        jhe jheVar2 = jheVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        krd krdVar2 = krdVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e R = LaunchActivity.R();
                        x51 b0 = !an.w1(R) ? x51.b0(R) : x51.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof hoc)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                jheVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!kq7.w1(sgbVar2.a).p5()) {
                                jheVar2.a(0L, Boolean.FALSE);
                                sgb.d0(context3, krdVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                lib libVar = new lib(context3, krdVar2, j2, 1, chatInvite2.title, new pfb(sgbVar2, zArr, str4, chatInvite2, jheVar2, (byte) 0), 0L);
                                libVar.setOnDismissListener(new qfb((byte) 0, jheVar2, zArr));
                                libVar.show();
                                return;
                            }
                        }
                        hoc hocVar = (hoc) tLObject2;
                        Utilities.d.b(new ofb(sgbVar2, hocVar, b2));
                        TLRPC.Updates updates2 = hocVar.updates;
                        x9c x9cVar = updates2.update;
                        long j3 = x9cVar instanceof jac ? -((jac) x9cVar).channel_id : 0L;
                        if (updates2.updates != null) {
                            for (int i = 0; i < hocVar.updates.updates.size(); i++) {
                                if (hocVar.updates.updates.get(i) instanceof jac) {
                                    j3 = -((jac) hocVar.updates.updates.get(i)).channel_id;
                                }
                            }
                        }
                        jheVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, qo6.M0(2131744447, null), an.X2(qo6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (ve6Var = launchActivity.z0) != null) {
                            ve6Var.c(true);
                        }
                        sgbVar2.Q(true);
                        sgbVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ ym7(sgb sgbVar, jhe jheVar, long j, String str, Context context, krd krdVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = sgbVar;
        this.e = jheVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = krdVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
