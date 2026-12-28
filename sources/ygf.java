// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ygf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhf b;

    public /* synthetic */ ygf(lhf lhfVar, byte b) {
        this.a = b;
        this.b = lhfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        lhf lhfVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (lhfVar.q0 && lhfVar.p0 && System.currentTimeMillis() - lhfVar.N0 > 500) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    lhfVar.N0 = System.currentTimeMillis();
                    lhfVar.d0.setRelativePosition(lhfVar.c0);
                    lhfVar.e0 = true;
                    lhfVar.K0 = true;
                    lhfVar.t0 = lhfVar.s0;
                    lhfVar.y();
                    break;
                }
                break;
            case 2:
                if (lhfVar.K0 && System.currentTimeMillis() - lhfVar.N0 > 500) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    lhfVar.N0 = System.currentTimeMillis();
                    lhfVar.c0.setRelativePosition(lhfVar.d0);
                    lhfVar.e0 = false;
                    lhfVar.K0 = false;
                    lhfVar.t0 = lhfVar.s0;
                    lhfVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - lhfVar.N0 >= 500) {
                    lhfVar.N0 = System.currentTimeMillis();
                    boolean z = lhfVar.F0;
                    if (!z && lhfVar.E0) {
                        lhfVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - lhfVar.N0 >= 500) {
                    lhfVar.N0 = System.currentTimeMillis();
                    if (lhfVar.E0) {
                        lhfVar.c(!lhfVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (lhfVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    lhfVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(lhfVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                lhfVar.g();
                break;
        }
    }
}
