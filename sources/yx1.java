// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yx1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ wqa a;
    public final /* synthetic */ xca b;

    public yx1(wqa wqaVar, xca xcaVar) {
        this.a = wqaVar;
        this.b = xcaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        wqa wqaVar = this.a;
        wqaVar.post(new co1(this, wqaVar, this.b, (byte) 10));
    }
}
