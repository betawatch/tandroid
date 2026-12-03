// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ syc b;

    public /* synthetic */ vyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                sycVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
