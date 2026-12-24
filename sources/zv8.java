// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PremiumPreviewFragment b;

    public /* synthetic */ zv8(PremiumPreviewFragment premiumPreviewFragment, byte b) {
        this.a = b;
        this.b = premiumPreviewFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PremiumPreviewFragment premiumPreviewFragment = this.b;
        switch (b) {
            case 0:
                premiumPreviewFragment.a.postOnAnimation(new zv8(premiumPreviewFragment, (byte) 2));
                break;
            case 1:
                premiumPreviewFragment.getMediaDataController().V0(false);
                break;
            default:
                premiumPreviewFragment.n0();
                break;
        }
    }
}
