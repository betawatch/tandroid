// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ym2 extends FrameLayout {
    public final qx a;
    public um2 b;
    public d8f c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public ym2(Activity activity, ip4 ip4Var) {
        super(activity);
        qx qxVar = new qx(this, activity);
        this.a = qxVar;
        qxVar.setAdapter(new wm2(this, activity, ip4Var, (byte) 0));
        qxVar.setLayoutManager(new tb6(0, false));
        qxVar.setClipToPadding(false);
        qxVar.setVisibility(8);
        qxVar.setWillNotDraw(false);
        qxVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(qxVar, nqh.c(56.0f, -1));
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e == z) {
            return;
        }
        this.e = z;
        qx qxVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            qxVar.invalidate();
            qxVar.setVisibility(z ? 0 : 8);
            return;
        }
        qxVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new ht1(this, (byte) 17));
        this.f.addListener(new y7((Object) this, z, (byte) 20));
        this.f.setInterpolator(h63.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(d8f d8fVar) {
        this.c = d8fVar;
    }

    public void setSelected(um2 um2Var) {
        this.b = um2Var;
        nm.a4(this.a);
    }
}
