// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class y7b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ z7b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7b(z7b z7bVar, Context context, float f) {
        super(context);
        this.b = z7bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u31.a(this.b.c, new ty(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u31.h(this.b.c);
    }
}
