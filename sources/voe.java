// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class voe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpe b;

    public /* synthetic */ voe(jpe jpeVar, byte b) {
        this.a = b;
        this.b = jpeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        jpe jpeVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    an.r(jpeVar.V0);
                    jpeVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (jpeVar.q0 && jpeVar.p0 && System.currentTimeMillis() - jpeVar.N0 > 500) {
                    an.r(jpeVar.V0);
                    jpeVar.U0 = false;
                    jpeVar.N0 = System.currentTimeMillis();
                    jpeVar.d0.setRelativePosition(jpeVar.c0);
                    jpeVar.e0 = true;
                    jpeVar.K0 = true;
                    jpeVar.t0 = jpeVar.s0;
                    jpeVar.y();
                    break;
                }
                break;
            case 2:
                if (jpeVar.K0 && System.currentTimeMillis() - jpeVar.N0 > 500) {
                    an.r(jpeVar.V0);
                    jpeVar.U0 = false;
                    jpeVar.N0 = System.currentTimeMillis();
                    jpeVar.c0.setRelativePosition(jpeVar.d0);
                    jpeVar.e0 = false;
                    jpeVar.K0 = false;
                    jpeVar.t0 = jpeVar.s0;
                    jpeVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - jpeVar.N0 >= 500) {
                    jpeVar.N0 = System.currentTimeMillis();
                    boolean z = jpeVar.F0;
                    if (!z && jpeVar.E0) {
                        jpeVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - jpeVar.N0 >= 500) {
                    jpeVar.N0 = System.currentTimeMillis();
                    if (jpeVar.E0) {
                        jpeVar.c(!jpeVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (jpeVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    jpeVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(jpeVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                jpeVar.g();
                break;
        }
    }
}
