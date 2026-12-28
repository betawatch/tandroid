// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xua extends FrameLayout {
    public final wua a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ zua e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xua(zua zuaVar, Context context) {
        super(context);
        this.e = zuaVar;
        setVisibility(4);
        wua wuaVar = new wua(zuaVar, context, (byte) 1);
        this.a = wuaVar;
        addView(wuaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.P == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        wua wuaVar;
        setVisibility(((!this.d || (wuaVar = this.e.P) == null) ? 4 : wuaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
