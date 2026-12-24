// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class xzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;

    public /* synthetic */ xzc(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$onGroupCallUpdated$16();
                break;
            case 1:
                voIPService.destroyConverting();
                break;
            case 2:
                voIPService.lambda$updateConnectionState$79();
                break;
            case 3:
                voIPService.lambda$updateConnectionState$80();
                break;
            case 4:
                voIPService.lambda$playConnectedSound$85();
                break;
            default:
                voIPService.lambda$onConnectionStateChanged$114();
                break;
        }
    }
}
