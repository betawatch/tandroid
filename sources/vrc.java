// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vrc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ msc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ vrc(msc mscVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = mscVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new xrc(mscVar, (byte) 8));
                int i = mscVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                ul.e3(new xrc(mscVar, (byte) 10));
                int i2 = mscVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
