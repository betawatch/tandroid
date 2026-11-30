// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wnc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ wnc(noc nocVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = nocVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        noc nocVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new ync(nocVar, (byte) 8));
                int i = nocVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                hl.d3(new ync(nocVar, (byte) 10));
                int i2 = nocVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
