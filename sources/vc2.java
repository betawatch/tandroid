// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vc2 extends FrameLayout implements kvb {
    public final ku a;
    public final RadialProgressView b;
    public final nvb c;
    public float d;
    public int e;

    public vc2(Context context, nvb nvbVar) {
        super(context);
        this.c = nvbVar;
        ku kuVar = new ku(this, context);
        this.a = kuVar;
        kuVar.setWillNotDraw(false);
        addView(kuVar, n0f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, nvbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(ul.M(28.0f));
        radialProgressView.setProgressColor(svb.w0(svb.i1(nvbVar) ? svb.Ka : svb.Zc, nvbVar));
        kuVar.addView(radialProgressView, n0f.e(32, 32, 17));
    }

    public final void a(float f, int i) {
        if (this.d != f) {
            invalidate();
        }
        this.d = f;
        this.e = i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // kvb
    public final void updateColors() {
        nvb nvbVar = this.c;
        try {
            this.b.setProgressColor(svb.w0(svb.i1(nvbVar) ? svb.Ka : svb.Zc, nvbVar));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
