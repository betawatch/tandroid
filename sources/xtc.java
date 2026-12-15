// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xtc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ouc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ xtc(ouc oucVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = oucVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new ztc(oucVar, (byte) 8));
                int i = oucVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                bm.f3(new ztc(oucVar, (byte) 10));
                int i2 = oucVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
