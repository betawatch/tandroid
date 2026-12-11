// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yc2 extends FrameLayout implements bwb {
    public final f6a a;
    public final RadialProgressView b;
    public final ewb c;
    public float d;
    public int e;

    public yc2(Context context, ewb ewbVar) {
        super(context);
        this.c = ewbVar;
        f6a f6aVar = new f6a(this, context);
        this.a = f6aVar;
        f6aVar.setWillNotDraw(false);
        addView(f6aVar, b1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, ewbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(am.M(28.0f));
        radialProgressView.setProgressColor(jwb.w0(jwb.i1(ewbVar) ? jwb.Ka : jwb.Zc, ewbVar));
        f6aVar.addView(radialProgressView, b1f.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // bwb
    public final void updateColors() {
        ewb ewbVar = this.c;
        try {
            this.b.setProgressColor(jwb.w0(jwb.i1(ewbVar) ? jwb.Ka : jwb.Zc, ewbVar));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
