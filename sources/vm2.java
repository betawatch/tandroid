// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vm2 extends FrameLayout {
    public final tw a;
    public rm2 b;
    public qic c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public vm2(Activity activity, jn4 jn4Var) {
        super(activity);
        tw twVar = new tw(this, activity);
        this.a = twVar;
        twVar.setAdapter(new tm2(this, activity, jn4Var, (byte) 0));
        twVar.setLayoutManager(new v86(0, false));
        twVar.setClipToPadding(false);
        twVar.setVisibility(8);
        twVar.setWillNotDraw(false);
        twVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(twVar, tye.c(56.0f, -1));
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

    public void setOnLayoutClick(qic qicVar) {
        this.c = qicVar;
    }

    public void setSelected(rm2 rm2Var) {
        this.b = rm2Var;
        ol.W3(this.a);
    }
}
