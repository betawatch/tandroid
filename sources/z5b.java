// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z5b extends FrameLayout {
    public final y5b a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ b6b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5b(b6b b6bVar, Context context) {
        super(context);
        this.e = b6bVar;
        setVisibility(4);
        y5b y5bVar = new y5b(b6bVar, context, (byte) 1);
        this.a = y5bVar;
        addView(y5bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        y5b y5bVar;
        setVisibility(((!this.d || (y5bVar = this.e.P) == null) ? 4 : y5bVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
