// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vl7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ vl7(ep7 ep7Var, Context context, ee eeVar, mr7 mr7Var, long j, nd2 nd2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = ep7Var;
        this.c = context;
        this.e = eeVar;
        this.f = mr7Var;
        this.b = j;
        this.g = nd2Var;
        this.h = eVar;
        this.i = tL_messages_migrateChat;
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
                ep7 ep7Var = (ep7) obj6;
                ee eeVar = (ee) obj5;
                mr7 mr7Var = (mr7) obj4;
                nd2 nd2Var = (nd2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (nd2Var != null) {
                        nd2Var.run();
                    }
                    cm.f3(new wm7((Object) ep7Var, (Object) mr7Var, (Object) context, (Object) eeVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        cm.f3(new re(eeVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7Var.Z3(updates, false);
                    cm.f3(new xn6((Object) mr7Var, (Object) updates, this.b, (byte) 7));
                    break;
                }
            default:
                final afb afbVar = (afb) obj6;
                final rvc rvcVar = (rvc) obj5;
                final String str = (String) obj4;
                final f6c f6cVar = (f6c) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                cm.f3(new Runnable() { // from class: rdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        vd6 vd6Var;
                        afb afbVar2 = afb.this;
                        TLObject tLObject2 = tLObject;
                        rvc rvcVar2 = rvcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        f6c f6cVar2 = f6cVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        d51 b0 = !cm.v1(Q) ? d51.b0(Q) : d51.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                rvcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, on6.a0(null, null, 2131743400, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!ep7.s1(afbVar2.a).j5()) {
                                rvcVar2.a(0L, Boolean.FALSE);
                                afb.d0(context3, f6cVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                ugb ugbVar = new ugb(context3, f6cVar2, j2, 1, chatInvite2.title, new uf8((Object) afbVar2, (Object) zArr, (Object) str4, (Object) chatInvite2, (Object) rvcVar2, (byte) 28), 0L);
                                ugbVar.setOnDismissListener(new ydb((byte) 0, rvcVar2, zArr));
                                ugbVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new xdb(afbVar2, tL_payments_paymentResult, b2));
                        TLRPC.Updates updates2 = tL_payments_paymentResult.updates;
                        TLRPC.Update update = updates2.update;
                        long j3 = update instanceof TL_update.TL_updateChannel ? -((TL_update.TL_updateChannel) update).channel_id : 0L;
                        if (updates2.updates != null) {
                            for (int i = 0; i < tL_payments_paymentResult.updates.updates.size(); i++) {
                                if (tL_payments_paymentResult.updates.updates.get(i) instanceof TL_update.TL_updateChannel) {
                                    j3 = -((TL_update.TL_updateChannel) tL_payments_paymentResult.updates.updates.get(i)).channel_id;
                                }
                            }
                        }
                        rvcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, on6.M0(2131744518, null), cm.V2(on6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null && (vd6Var = launchActivity.z0) != null) {
                            vd6Var.c(true);
                        }
                        afbVar2.Q(true);
                        afbVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ vl7(afb afbVar, rvc rvcVar, long j, String str, Context context, f6c f6cVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = afbVar;
        this.e = rvcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = f6cVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
