// default package

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yi5 implements View.OnClickListener {
    public final t04 a = new t04(this, (byte) 13);
    public final /* synthetic */ nl5 b;

    public yi5(nl5 nl5Var) {
        this.b = nl5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        ms5 ms5Var;
        int i;
        nl5 nl5Var = this.b;
        wi5 wi5Var = nl5Var.v1;
        lre lreVar = nl5Var.u1;
        k5 k5Var = nl5Var.m1;
        qi9 qi9Var = nl5Var.D2;
        if (nl5Var.S2 == null || (b = nl5Var.y3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (nl5Var.z3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            nl5Var.z3 = true;
            ofd ofdVar = new ofd();
            vg2 vg2Var = nl5Var.S2;
            ofdVar.call = vg2Var.h(vg2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(ofdVar, new RequestDelegate(this) { // from class: xi5
                public final /* synthetic */ yi5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    yi5 yi5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                wp7.w1(yi5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                wp7.w1(yi5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (ms5Var = nl5Var.f2) != null) {
                ms5Var.a();
            }
            rfd rfdVar = new rfd();
            vg2 vg2Var2 = nl5Var.S2;
            rfdVar.call = vg2Var2.h(vg2Var2.a);
            TLRPC.GroupCall groupCall = nl5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            rfdVar.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(rfdVar, new RequestDelegate(this) { // from class: xi5
                public final /* synthetic */ yi5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    yi5 yi5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                wp7.w1(yi5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                wp7.w1(yi5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            nl5Var.D1(nl5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = nl5Var.L3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = nl5Var.y3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    nl5Var.D1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    lreVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = nl5Var.a2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    a2h.c(R.raw.permission_request_microphone, 2131742728, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new wo0((byte) 15));
                    return;
                }
                nl5Var.D1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                lreVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (nl5Var.c1() || nl5Var.E2) {
            return;
        }
        nl5Var.E2 = true;
        an.E3(lreVar.getTextView());
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused3) {
        }
        int nextInt = Utilities.b.nextInt(100);
        byte b5 = 120;
        if (nextInt >= 32) {
            b2 = 240;
            if (nextInt >= 64) {
                b5 = 420;
                if (nextInt >= 97) {
                    b2 = 540;
                    if (nextInt != 98) {
                        b5 = 720;
                    }
                }
            }
            byte b6 = b2;
            b2 = b5;
            b5 = b6;
        }
        qi9Var.L(b5);
        qi9Var.O(b5 - 1, this.a);
        wi5Var.setAnimation(qi9Var);
        qi9Var.I(b2);
        wi5Var.d();
        if (nl5Var.y3 == 2) {
            long F1 = hh7.F1(((TLRPC.GroupCallParticipant) nl5Var.S2.d.f(hh7.F1(nl5Var.t2))).peer);
            VoIPService.getSharedInstance().editCallMember(cm3.D(F1) ? wp7.w1(k5Var.a).b2(Long.valueOf(F1)) : wp7.w1(k5Var.a).O0(Long.valueOf(-F1)), null, null, null, Boolean.TRUE, null);
            nl5Var.D1(4, true);
        }
    }
}
