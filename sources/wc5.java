// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wc5 implements ss7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ l5 c;

    public wc5(long j, LaunchActivity launchActivity, l5 l5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = l5Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ed2 ed2Var;
        tyb tybVar;
        if (VoIPService.getSharedInstance() != null) {
            ws7.e().n(this, ws7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (ed2Var = sharedInstance.groupCall) == null || (tybVar = ed2Var.b) == null || tybVar.id != this.a || this.b.isFinishing()) {
                return;
            }
            rd5.O0(this.b, this.c, null, null, false, null);
        }
    }
}
