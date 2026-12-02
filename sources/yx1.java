// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
