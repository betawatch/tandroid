// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vsf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktf b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ vsf(ktf ktfVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = ktfVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        ktf ktfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new xsf(ktfVar, (byte) 8));
                int i = ktfVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                pm.h3(new xsf(ktfVar, (byte) 10));
                int i2 = ktfVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
