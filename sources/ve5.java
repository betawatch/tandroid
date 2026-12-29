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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ve5 implements View.OnClickListener {
    public final ru3 a = new ru3(this, (byte) 14);
    public final /* synthetic */ og5 b;

    public ve5(og5 og5Var) {
        this.b = og5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        bn5 bn5Var;
        int i;
        og5 og5Var = this.b;
        rj1 rj1Var = og5Var.v1;
        hnf hnfVar = og5Var.u1;
        j5 j5Var = og5Var.m1;
        ic9 ic9Var = og5Var.D2;
        if (og5Var.S2 == null || (b = og5Var.y3) == 3) {
            return;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (b == 5) {
            if (og5Var.z3) {
                return;
            }
            try {
                view.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            og5Var.z3 = true;
            tbe tbeVar = new tbe();
            oe2 oe2Var = og5Var.S2;
            tbeVar.call = oe2Var.h(oe2Var.a);
            ConnectionsManager.getInstance(j5Var.a).sendRequest(tbeVar, new RequestDelegate(this) { // from class: ue5
                public final /* synthetic */ ve5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b2;
                    ve5 ve5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (b == 7 || b == 6) {
            if (b == 6 && (bn5Var = og5Var.f2) != null) {
                bn5Var.a();
            }
            wbe wbeVar = new wbe();
            oe2 oe2Var2 = og5Var.S2;
            wbeVar.call = oe2Var2.h(oe2Var2.a);
            r3c r3cVar = og5Var.S2.b;
            boolean z = !r3cVar.schedule_start_subscribed;
            r3cVar.schedule_start_subscribed = z;
            wbeVar.subscribed = z;
            ConnectionsManager.getInstance(j5Var.a).sendRequest(wbeVar, new RequestDelegate(this) { // from class: ue5
                public final /* synthetic */ ve5 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b4 = b3;
                    ve5 ve5Var = this.b;
                    switch (b4) {
                        case 0:
                            if (tLObject != null) {
                                mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
                                break;
                            }
                            break;
                        default:
                            if (tLObject != null) {
                                mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
                                break;
                            }
                            break;
                    }
                }
            });
            og5Var.D1(og5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
            return;
        }
        if (VoIPService.getSharedInstance() == null || (i = og5Var.L3) == 1 || i == 2 || i == 6 || i == 5) {
            return;
        }
        byte b4 = og5Var.y3;
        if (b4 != 2 && b4 != 4) {
            try {
                if (b4 != 0) {
                    og5Var.D1(0, true);
                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                    hnfVar.performHapticFeedback(3, 2);
                    return;
                }
                LaunchActivity launchActivity = og5Var.a2;
                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    gyh.c(R.raw.permission_request_microphone, 2131742693, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ao0((byte) 15));
                    return;
                }
                og5Var.D1(1, true);
                VoIPService.getSharedInstance().setMicMute(false, false, true);
                hnfVar.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if (og5Var.c1() || og5Var.E2) {
            return;
        }
        og5Var.E2 = true;
        nm.E3(hnfVar.getTextView());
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
        ic9Var.L(b5);
        ic9Var.O(b5 - 1, this.a);
        rj1Var.setAnimation(ic9Var);
        ic9Var.I(b2);
        rj1Var.d();
        if (og5Var.y3 == 2) {
            long G1 = dc7.G1(((u3c) og5Var.S2.d.f(dc7.G1(og5Var.t2))).peer);
            VoIPService.getSharedInstance().editCallMember(gj3.D(G1) ? mk7.w1(j5Var.a).b2(Long.valueOf(G1)) : mk7.w1(j5Var.a).O0(Long.valueOf(-G1)), null, null, null, Boolean.TRUE, null);
            og5Var.D1(4, true);
        }
    }
}
