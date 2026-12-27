// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ze2 extends FrameLayout implements hrd {
    public final pga a;
    public final RadialProgressView b;
    public final krd c;
    public final gra d;
    public float e;
    public int f;

    public ze2(Context context, krd krdVar) {
        super(context);
        this.c = krdVar;
        this.d = new gra(krdVar);
        pga pgaVar = new pga(this, context);
        this.a = pgaVar;
        pgaVar.setWillNotDraw(false);
        addView(pgaVar, tzg.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, krdVar);
        this.b = radialProgressView;
        radialProgressView.setSize(an.M(28.0f));
        radialProgressView.setProgressColor(ord.u0(ord.h1(krdVar) ? ord.Ea : ord.Tc, krdVar));
        pgaVar.addView(radialProgressView, tzg.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // hrd
    public final void updateColors() {
        krd krdVar = this.c;
        try {
            this.b.setProgressColor(ord.u0(ord.h1(krdVar) ? ord.Ea : ord.Tc, krdVar));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
