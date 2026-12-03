// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class x7b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ y7b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7b(y7b y7bVar, Context context, float f) {
        super(context);
        this.b = y7bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t31.a(this.b.c, new sy(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t31.h(this.b.c);
    }
}
