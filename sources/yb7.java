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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ yb7(ef7 ef7Var, Context context, id idVar, ph7 ph7Var, long j, ma2 ma2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = ef7Var;
        this.c = context;
        this.e = idVar;
        this.f = ph7Var;
        this.b = j;
        this.g = ma2Var;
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
                ef7 ef7Var = (ef7) obj6;
                id idVar = (id) obj5;
                ph7 ph7Var = (ph7) obj4;
                ma2 ma2Var = (ma2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (ma2Var != null) {
                        ma2Var.run();
                    }
                    hl.d3(new bd7((Object) ef7Var, (Object) ph7Var, (Object) context, (Object) idVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        hl.d3(new vd(idVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ef7Var.Y3(updates, false);
                    hl.d3(new is6((Object) ph7Var, (Object) updates, this.b, (byte) 6));
                    break;
                }
            default:
                final e1b e1bVar = (e1b) obj6;
                final ggc ggcVar = (ggc) obj5;
                final String str = (String) obj4;
                final trb trbVar = (trb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                hl.d3(new Runnable() { // from class: uza
                    @Override // java.lang.Runnable
                    public final void run() {
                        d46 d46Var;
                        e1b e1bVar2 = e1b.this;
                        TLObject tLObject2 = tLObject;
                        ggc ggcVar2 = ggcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        trb trbVar2 = trbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        e31 b0 = !hl.t1(Q) ? e31.b0(Q) : e31.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                ggcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!ef7.s1(e1bVar2.a).i5()) {
                                ggcVar2.a(0L, Boolean.FALSE);
                                e1b.d0(context3, trbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                x2b x2bVar = new x2b(context3, trbVar2, j2, 1, chatInvite2.title, new fs7(e1bVar2, zArr, str4, chatInvite2, ggcVar2, (byte) 27), 0L);
                                x2bVar.setOnDismissListener(new b0b((byte) 0, ggcVar2, zArr));
                                x2bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.c(new a0b(e1bVar2, tL_payments_paymentResult, b2));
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
                        ggcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, xd6.M0(2131744643, null), hl.T2(xd6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (d46Var = launchActivity.w0) != null) {
                            d46Var.c(true);
                        }
                        e1bVar2.Q(true);
                        e1bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ yb7(e1b e1bVar, ggc ggcVar, long j, String str, Context context, trb trbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = e1bVar;
        this.e = ggcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = trbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
