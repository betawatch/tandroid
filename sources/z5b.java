// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class z5b extends FrameLayout {
    public final /* synthetic */ float a;
    public final /* synthetic */ a6b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5b(a6b a6bVar, Context context, float f) {
        super(context);
        this.b = a6bVar;
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w21.a(this.b.c, new s10(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w21.h(this.b.c);
    }
}
