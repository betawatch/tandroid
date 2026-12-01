// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yx1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ vqa a;
    public final /* synthetic */ wca b;

    public yx1(vqa vqaVar, wca wcaVar) {
        this.a = vqaVar;
        this.b = wcaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        vqa vqaVar = this.a;
        vqaVar.post(new co1(this, vqaVar, this.b, (byte) 10));
    }
}
