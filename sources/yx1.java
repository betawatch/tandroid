// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
