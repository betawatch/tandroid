// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ol.d3(new aqc(qqcVar, (byte) 8));
                int i = qqcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                ol.d3(new aqc(qqcVar, (byte) 10));
                int i2 = qqcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
