// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xsf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mtf b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ xsf(mtf mtfVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = mtfVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        mtf mtfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new zsf(mtfVar, (byte) 8));
                int i = mtfVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                pm.h3(new zsf(mtfVar, (byte) 10));
                int i2 = mtfVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
