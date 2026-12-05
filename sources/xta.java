// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xta extends FrameLayout {
    public final vta a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ bua e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xta(bua buaVar, Context context) {
        super(context);
        this.e = buaVar;
        setVisibility(4);
        vta vtaVar = new vta(buaVar, context, (byte) 1);
        this.a = vtaVar;
        addView(vtaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        if (this.e.M == null) {
            return;
        }
        setTranslationX((r1.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((r0.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        vta vtaVar;
        setVisibility(((!this.d || (vtaVar = this.e.M) == null) ? 4 : vtaVar.getVisibility()) == 0 ? 0 : 4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
