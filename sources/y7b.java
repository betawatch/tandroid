// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        t31.a(this.b.c, new sy(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t31.h(this.b.c);
    }
}
