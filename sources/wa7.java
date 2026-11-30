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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ wa7(ce7 ce7Var, Context context, hd hdVar, mg7 mg7Var, long j, la2 la2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = ce7Var;
        this.c = context;
        this.e = hdVar;
        this.f = mg7Var;
        this.b = j;
        this.g = la2Var;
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
                ce7 ce7Var = (ce7) obj6;
                hd hdVar = (hd) obj5;
                mg7 mg7Var = (mg7) obj4;
                la2 la2Var = (la2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (la2Var != null) {
                        la2Var.run();
                    }
                    gl.d3(new zb7((Object) ce7Var, (Object) mg7Var, (Object) context, (Object) hdVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        gl.d3(new ud(hdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7Var.Y3(updates, false);
                    gl.d3(new fr6((Object) mg7Var, (Object) updates, this.b, (byte) 6));
                    break;
                }
            default:
                final wza wzaVar = (wza) obj6;
                final zec zecVar = (zec) obj5;
                final String str = (String) obj4;
                final kqb kqbVar = (kqb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                gl.d3(new Runnable() { // from class: nya
                    @Override // java.lang.Runnable
                    public final void run() {
                        a36 a36Var;
                        wza wzaVar2 = wza.this;
                        TLObject tLObject2 = tLObject;
                        zec zecVar2 = zecVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        kqb kqbVar2 = kqbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        e31 b0 = !gl.t1(Q) ? e31.b0(Q) : e31.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                zecVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!ce7.s1(wzaVar2.a).i5()) {
                                zecVar2.a(0L, Boolean.FALSE);
                                wza.d0(context3, kqbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                r1b r1bVar = new r1b(context3, kqbVar2, j2, 1, chatInvite2.title, new xq7((Object) wzaVar2, (Object) zArr, (Object) str4, (Object) chatInvite2, (Object) zecVar2, (byte) 27), 0L);
                                r1bVar.setOnDismissListener(new uya((byte) 0, zecVar2, zArr));
                                r1bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.c(new tya(wzaVar2, tL_payments_paymentResult, b2));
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
                        zecVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, sc6.M0(2131744643, null), gl.T2(sc6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (a36Var = launchActivity.w0) != null) {
                            a36Var.c(true);
                        }
                        wzaVar2.Q(true);
                        wzaVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ wa7(wza wzaVar, zec zecVar, long j, String str, Context context, kqb kqbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = wzaVar;
        this.e = zecVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = kqbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
