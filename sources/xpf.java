// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xpf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ upf b;

    public /* synthetic */ xpf(upf upfVar, byte b) {
        this.a = b;
        this.b = upfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        upf upfVar = this.b;
        switch (b) {
            case 0:
                upfVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                upfVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
