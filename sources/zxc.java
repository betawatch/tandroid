// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wxc b;

    public /* synthetic */ zxc(wxc wxcVar, byte b) {
        this.a = b;
        this.b = wxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wxc wxcVar = this.b;
        switch (b) {
            case 0:
                wxcVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                wxcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
