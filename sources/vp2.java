// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class vp2 extends FrameLayout {
    public final hy a;
    public rp2 b;
    public kyc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public vp2(Activity activity, nt4 nt4Var) {
        super(activity);
        hy hyVar = new hy(this, activity);
        this.a = hyVar;
        hyVar.setAdapter(new tp2(this, activity, nt4Var, (byte) 0));
        hyVar.setLayoutManager(new di6(0, false));
        hyVar.setClipToPadding(false);
        hyVar.setVisibility(8);
        hyVar.setWillNotDraw(false);
        hyVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(hyVar, mgf.c(56.0f, -1));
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
        hy hyVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            hyVar.invalidate();
            hyVar.setVisibility(z ? 0 : 8);
            return;
        }
        hyVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new cv1(this, (byte) 17));
        this.f.addListener(new a8((byte) 20, (Object) this, z));
        this.f.setInterpolator(m93.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(kyc kycVar) {
        this.c = kycVar;
    }

    public void setSelected(rp2 rp2Var) {
        this.b = rp2Var;
        cn.Z3(this.a);
    }
}
