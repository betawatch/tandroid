// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class x4f implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x4f(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new fqa(this.b, (Object) tLObject, (String) this.c, this.d, (byte) 17));
                break;
            case 1:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (bvbVar != null) {
                    pm.h3(new qwe((Object) twoStepVerificationActivity, (Object) bvbVar, (byte) 20));
                    break;
                } else {
                    Utilities.e.b(new fqa((Object) twoStepVerificationActivity, (Object) bArr, tLObject, (Object) bArr2, (byte) 21));
                    break;
                }
            case 2:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((xmc) this.c, (dke) this.d, tLObject, bvbVar);
                break;
            case 3:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (puf) this.d, tLObject, bvbVar);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (puf) this.d, tLObject, bvbVar);
                break;
        }
    }
}
