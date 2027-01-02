// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ysf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktf b;

    public /* synthetic */ ysf(ktf ktfVar, byte b) {
        this.a = b;
        this.b = ktfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        ktf ktfVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    pm.r(ktfVar.V0);
                    ktfVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (ktfVar.q0 && ktfVar.p0 && System.currentTimeMillis() - ktfVar.N0 > 500) {
                    pm.r(ktfVar.V0);
                    ktfVar.U0 = false;
                    ktfVar.N0 = System.currentTimeMillis();
                    ktfVar.d0.setRelativePosition(ktfVar.c0);
                    ktfVar.e0 = true;
                    ktfVar.K0 = true;
                    ktfVar.t0 = ktfVar.s0;
                    ktfVar.y();
                    break;
                }
                break;
            case 2:
                if (ktfVar.K0 && System.currentTimeMillis() - ktfVar.N0 > 500) {
                    pm.r(ktfVar.V0);
                    ktfVar.U0 = false;
                    ktfVar.N0 = System.currentTimeMillis();
                    ktfVar.c0.setRelativePosition(ktfVar.d0);
                    ktfVar.e0 = false;
                    ktfVar.K0 = false;
                    ktfVar.t0 = ktfVar.s0;
                    ktfVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - ktfVar.N0 >= 500) {
                    ktfVar.N0 = System.currentTimeMillis();
                    boolean z = ktfVar.F0;
                    if (!z && ktfVar.E0) {
                        ktfVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - ktfVar.N0 >= 500) {
                    ktfVar.N0 = System.currentTimeMillis();
                    if (ktfVar.E0) {
                        ktfVar.c(!ktfVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (ktfVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    ktfVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(ktfVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                ktfVar.g();
                break;
        }
    }
}
