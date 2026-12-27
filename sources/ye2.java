// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ye2 extends FrameLayout implements ypd {
    public final qfa a;
    public final RadialProgressView b;
    public final bqd c;
    public final hqa d;
    public float e;
    public int f;

    public ye2(Context context, bqd bqdVar) {
        super(context);
        this.c = bqdVar;
        this.d = new hqa(bqdVar);
        qfa qfaVar = new qfa(this, context);
        this.a = qfaVar;
        qfaVar.setWillNotDraw(false);
        addView(qfaVar, hyg.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, bqdVar);
        this.b = radialProgressView;
        radialProgressView.setSize(an.M(28.0f));
        radialProgressView.setProgressColor(fqd.u0(fqd.h1(bqdVar) ? fqd.Ea : fqd.Tc, bqdVar));
        qfaVar.addView(radialProgressView, hyg.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar = this.c;
        try {
            this.b.setProgressColor(fqd.u0(fqd.h1(bqdVar) ? fqd.Ea : fqd.Tc, bqdVar));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
