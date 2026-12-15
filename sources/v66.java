// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v66 implements tb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sda b;

    public /* synthetic */ v66(sda sdaVar, byte b) {
        this.a = b;
        this.b = sdaVar;
    }

    @Override // tb8
    public final void c(int i) {
        byte b = this.a;
        sda sdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    sdaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    sdaVar.run();
                    break;
                }
                break;
        }
    }
}
