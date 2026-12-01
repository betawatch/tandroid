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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    public /* synthetic */ zc7(fg7 fg7Var, Context context, hd hdVar, qi7 qi7Var, long j, kb2 kb2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = fg7Var;
        this.c = context;
        this.e = hdVar;
        this.f = qi7Var;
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
                qi7 qi7Var = (qi7) obj4;
                kb2 kb2Var = (kb2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (kb2Var != null) {
                        kb2Var.run();
                    }
                    gl.d3(new ce7((Object) fg7Var, (Object) qi7Var, (Object) context, (Object) hdVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        gl.d3(new ud(hdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7Var.Y3(updates, false);
                    gl.d3(new gt6((Object) qi7Var, (Object) updates, this.b, (byte) 6));
                    break;
                }
            default:
                final i2b i2bVar = (i2b) obj6;
                final lhc lhcVar = (lhc) obj5;
                final String str = (String) obj4;
                final ysb ysbVar = (ysb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                gl.d3(new Runnable() { // from class: y0b
                    @Override // java.lang.Runnable
                    public final void run() {
                        b56 b56Var;
                        i2b i2bVar2 = i2b.this;
                        TLObject tLObject2 = tLObject;
                        lhc lhcVar2 = lhcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        ysb ysbVar2 = ysbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        p31 b0 = !gl.t1(Q) ? p31.b0(Q) : p31.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                lhcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!fg7.s1(i2bVar2.a).i5()) {
                                lhcVar2.a(0L, Boolean.FALSE);
                                i2b.d0(context3, ysbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                b4b b4bVar = new b4b(context3, ysbVar2, j2, 1, chatInvite2.title, new it7(i2bVar2, zArr, str4, chatInvite2, lhcVar2, (byte) 27), 0L);
                                b4bVar.setOnDismissListener(new f1b((byte) 0, lhcVar2, zArr));
                                b4bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.c(new e1b(i2bVar2, tL_payments_paymentResult, b2));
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
                        lhcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, ve6.M0(2131744643, null), gl.T2(ve6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (b56Var = launchActivity.w0) != null) {
                            b56Var.c(true);
                        }
                        i2bVar2.Q(true);
                        i2bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ zc7(i2b i2bVar, lhc lhcVar, long j, String str, Context context, ysb ysbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = i2bVar;
        this.e = lhcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = ysbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
