// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xpc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pqc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ xpc(pqc pqcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = pqcVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        pqc pqcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new zpc(pqcVar, (byte) 8));
                int i = pqcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                ol.d3(new zpc(pqcVar, (byte) 10));
                int i2 = pqcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
