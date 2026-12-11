// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zua extends FrameLayout {
    public final yua a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ bva e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zua(bva bvaVar, Context context) {
        super(context);
        this.e = bvaVar;
        setVisibility(4);
        yua yuaVar = new yua(bvaVar, context, (byte) 1);
        this.a = yuaVar;
        addView(yuaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        yua yuaVar;
        setVisibility(((!this.d || (yuaVar = this.e.M) == null) ? 4 : yuaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
