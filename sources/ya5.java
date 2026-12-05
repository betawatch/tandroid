// default package

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ya5 implements View.OnClickListener {
    public final hw3 a = new hw3(this, (byte) 13);
    public final /* synthetic */ nd5 b;

    public ya5(nd5 nd5Var) {
        this.b = nd5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        pk5 pk5Var;
        int i;
        nd5 nd5Var = this.b;
        wa5 wa5Var = nd5Var.s1;
        cuc cucVar = nd5Var.r1;
        k5 k5Var = nd5Var.j1;
        u89 u89Var = nd5Var.A2;
        if (nd5Var.P2 == null || (b = nd5Var.v3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (nd5Var.w3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            nd5Var.w3 = true;
            TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
            le2 le2Var = nd5Var.P2;
            startscheduledgroupcall.call = le2Var.h(le2Var.a);
            ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) { // from class: xa5
                public final /* synthetic */ ya5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    ya5 ya5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (pk5Var = nd5Var.c2) != null) {
                pk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            le2 le2Var2 = nd5Var.P2;
            togglegroupcallstartsubscription.call = le2Var2.h(le2Var2.a);
            TLRPC.GroupCall groupCall = nd5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) { // from class: xa5
                public final /* synthetic */ ya5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    ya5 ya5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            nd5Var.C1(nd5Var.P2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = nd5Var.I3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = nd5Var.v3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    nd5Var.C1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    cucVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = nd5Var.X1;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    d4f.c(R.raw.permission_request_microphone, 2131742876, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new zm0((byte) 15));
                    return;
                }
                nd5Var.C1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                cucVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (nd5Var.b1() || nd5Var.B2) {
            return;
        }
        nd5Var.B2 = true;
        pl.B3(cucVar.getTextView());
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
        u89Var.L(b5);
        u89Var.O(b5 - 1, this.a);
        wa5Var.setAnimation(u89Var);
        u89Var.I(b2);
        wa5Var.d();
        if (nd5Var.v3 == 2) {
            long C1 = e97.C1(((TLRPC.GroupCallParticipant) nd5Var.P2.d.f(e97.C1(nd5Var.q2))).peer);
            VoIPService.getSharedInstance().editCallMember(uh3.D(C1) ? kh7.s1(k5Var.a).X1(Long.valueOf(C1)) : kh7.s1(k5Var.a).M0(Long.valueOf(-C1)), null, null, null, Boolean.TRUE, null);
            nd5Var.C1(4, true);
        }
    }
}
