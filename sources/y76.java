// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y76 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y76(int i, long j, cnc cncVar, boolean z) {
        this.b = z;
        this.c = i;
        this.d = j;
        this.e = cncVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                bm.f3(new hq3((LaunchActivity) obj, tLObject, this.c, this.d, this.b));
                break;
            default:
                bm.f3(new hq3(tL_error, this.b, this.c, this.d, (cnc) obj));
                break;
        }
    }

    public /* synthetic */ y76(LaunchActivity launchActivity, int i, long j, boolean z) {
        this.e = launchActivity;
        this.c = i;
        this.d = j;
        this.b = z;
    }
}
