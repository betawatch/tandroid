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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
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

    public /* synthetic */ zc7(fg7 fg7Var, Context context, hd hdVar, pi7 pi7Var, long j, kb2 kb2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = fg7Var;
        this.c = context;
        this.e = hdVar;
        this.f = pi7Var;
        this.b = j;
        this.g = kb2Var;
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
                fg7 fg7Var = (fg7) obj6;
                hd hdVar = (hd) obj5;
                pi7 pi7Var = (pi7) obj4;
                kb2 kb2Var = (kb2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (kb2Var != null) {
                        kb2Var.run();
                    }
                    gl.d3(new ce7((Object) fg7Var, (Object) pi7Var, (Object) context, (Object) hdVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        gl.d3(new ud(hdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7Var.Y3(updates, false);
                    gl.d3(new ft6((Object) pi7Var, (Object) updates, this.b, (byte) 6));
                    break;
                }
            default:
                final j2b j2bVar = (j2b) obj6;
                final ohc ohcVar = (ohc) obj5;
                final String str = (String) obj4;
                final atb atbVar = (atb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                gl.d3(new Runnable() { // from class: z0b
                    @Override // java.lang.Runnable
                    public final void run() {
                        a56 a56Var;
                        j2b j2bVar2 = j2b.this;
                        TLObject tLObject2 = tLObject;
                        ohc ohcVar2 = ohcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        atb atbVar2 = atbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        p31 b0 = !gl.t1(Q) ? p31.b0(Q) : p31.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                ohcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!fg7.s1(j2bVar2.a).i5()) {
                                ohcVar2.a(0L, Boolean.FALSE);
                                j2b.d0(context3, atbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                c4b c4bVar = new c4b(context3, atbVar2, j2, 1, chatInvite2.title, new jt7(j2bVar2, zArr, str4, chatInvite2, ohcVar2, (byte) 27), 0L);
                                c4bVar.setOnDismissListener(new g1b((byte) 0, ohcVar2, zArr));
                                c4bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.c(new f1b(j2bVar2, tL_payments_paymentResult, b2));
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
                        ohcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, ue6.M0(2131744638, null), gl.T2(ue6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (a56Var = launchActivity.w0) != null) {
                            a56Var.c(true);
                        }
                        j2bVar2.Q(true);
                        j2bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ zc7(j2b j2bVar, ohc ohcVar, long j, String str, Context context, atb atbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = j2bVar;
        this.e = ohcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = atbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
