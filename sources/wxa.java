// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wxa implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ wxa(p0b p0bVar, pd pdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = p0bVar;
        this.n = pdVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.h = j3;
        this.f = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                p0b p0bVar = this.b;
                pd pdVar = (pd) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                p0bVar.getClass();
                pdVar.b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error == null) {
                            p0bVar.j().t(of6.M0(2131743520, null), null).k(false);
                            break;
                        } else {
                            p0bVar.j().t(b41.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        p0bVar.dismiss();
                        b3b.v(p0bVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            o7b o7bVar = new o7b(bundle);
                            iu0.g(p0bVar.a).h(j, true);
                            iu0.g(p0bVar.a).l(j);
                            o7bVar.whenFullyVisible(new gwa(o7bVar, j3, (byte) 2));
                            S.presentFragment(o7bVar);
                            break;
                        } else {
                            TLRPC.UserFull Y1 = yg7.s1(p0bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            b3b.v(p0bVar.a, false).L();
                            b3b.v(p0bVar.a, false).Q(true);
                            if (!(S instanceof e5b)) {
                                e5b e5bVar = new e5b();
                                e5bVar.whenFullyVisible(new gwa(e5bVar, j3, (byte) 1));
                                S.presentFragment(e5bVar);
                                break;
                            } else {
                                b41.b0(S).I(R.raw.stars_topup, of6.M0(2131750172, null), of6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                p0b p0bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                pic picVar = (pic) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!yg7.s1(p0bVar2.a).h5()) {
                            p0bVar2.b2.setLoading(false);
                            b3b.d0(p0bVar2.getContext(), p0bVar2.H0);
                            break;
                        } else {
                            b3b v = b3b.v(p0bVar2.a, false);
                            k40 k40Var = new k40(p0bVar2, j6, j4, picVar, (byte) 15);
                            v.e = false;
                            v.n(k40Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        picVar.a(tL_error2);
                        p0bVar2.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    yg7.s1(p0bVar2.a).i4(tL_payments_paymentResult.updates.users, false);
                    yg7.s1(p0bVar2.a).b4(tL_payments_paymentResult.updates.chats, false);
                    b3b.v(p0bVar2.a, false).Q(false);
                    b3b.v(p0bVar2.a, false).M(j4);
                    b3b.v(p0bVar2.a, false).M(j5);
                    b3b.v(p0bVar2.a, false).L();
                    picVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            t31 I = b41.b0(S2).I(R.raw.forward, of6.M0(2131749835, null), ol.T2(of6.a0(null, null, 2131749836, p0bVar2.n1(), uh3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            bw1 ga = bw1.ga(j4);
                            ga.whenFullyVisible(new cya(p0bVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        }
                    }
                    Utilities.d.c(new hya(p0bVar2, tL_payments_paymentResult, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wxa(p0b p0bVar, TLObject tLObject, long j, long j2, pic picVar, TLRPC.TL_error tL_error, long j3) {
        this.b = p0bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = picVar;
        this.f = tL_error;
        this.h = j3;
    }
}
