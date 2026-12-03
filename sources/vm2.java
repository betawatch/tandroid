// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vm2 extends FrameLayout {
    public final tw a;
    public rm2 b;
    public pic c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public vm2(Activity activity, in4 in4Var) {
        super(activity);
        tw twVar = new tw(this, activity);
        this.a = twVar;
        twVar.setAdapter(new tm2(this, activity, in4Var, (byte) 0));
        twVar.setLayoutManager(new u86(0, false));
        twVar.setClipToPadding(false);
        twVar.setVisibility(8);
        twVar.setWillNotDraw(false);
        twVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(twVar, sye.c(56.0f, -1));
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
        tw twVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            twVar.invalidate();
            twVar.setVisibility(z ? 0 : 8);
            return;
        }
        twVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new gt1(this, (byte) 16));
        this.f.addListener(new y7((byte) 21, (Object) this, z));
        this.f.setInterpolator(j63.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(pic picVar) {
        this.c = picVar;
    }

    public void setSelected(rm2 rm2Var) {
        this.b = rm2Var;
        ol.W3(this.a);
    }
}
