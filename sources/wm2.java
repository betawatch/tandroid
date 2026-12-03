// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wm2 extends FrameLayout {
    public final uw a;
    public sm2 b;
    public qic c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public wm2(Activity activity, kn4 kn4Var) {
        super(activity);
        uw uwVar = new uw(this, activity);
        this.a = uwVar;
        uwVar.setAdapter(new um2(this, activity, kn4Var, (byte) 0));
        uwVar.setLayoutManager(new w86(0, false));
        uwVar.setClipToPadding(false);
        uwVar.setVisibility(8);
        uwVar.setWillNotDraw(false);
        uwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(uwVar, sye.c(56.0f, -1));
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
        uw uwVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            uwVar.invalidate();
            uwVar.setVisibility(z ? 0 : 8);
            return;
        }
        uwVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new ht1(this, (byte) 16));
        this.f.addListener(new y7((byte) 21, (Object) this, z));
        this.f.setInterpolator(k63.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(qic qicVar) {
        this.c = qicVar;
    }

    public void setSelected(sm2 sm2Var) {
        this.b = sm2Var;
        pl.X3(this.a);
    }
}
