// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vgf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhf b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ vgf(lhf lhfVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = lhfVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        lhf lhfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new xgf(lhfVar, (byte) 8));
                int i = lhfVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                nm.h3(new xgf(lhfVar, (byte) 10));
                int i2 = lhfVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
