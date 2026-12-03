// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ypc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qqc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ ypc(qqc qqcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = qqcVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new aqc(qqcVar, (byte) 8));
                int i = qqcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                pl.e3(new aqc(qqcVar, (byte) 10));
                int i2 = qqcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
