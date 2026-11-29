// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class z4b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ a5b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4b(a5b a5bVar, Context context, float f) {
        super(context);
        this.b = a5bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v31.a(this.b.c, new s20(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v31.h(this.b.c);
    }
}
