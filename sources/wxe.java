// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ txe b;

    public /* synthetic */ wxe(txe txeVar, byte b) {
        this.a = b;
        this.b = txeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        txe txeVar = this.b;
        switch (b) {
            case 0:
                txeVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                txeVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
