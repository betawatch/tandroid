// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxc b;

    public /* synthetic */ yxc(vxc vxcVar, byte b) {
        this.a = b;
        this.b = vxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vxc vxcVar = this.b;
        switch (b) {
            case 0:
                vxcVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                vxcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
