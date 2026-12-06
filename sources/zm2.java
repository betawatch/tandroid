// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zm2 extends FrameLayout {
    public final zw a;
    public vm2 b;
    public mkc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public zm2(Activity activity, un4 un4Var) {
        super(activity);
        zw zwVar = new zw(this, activity);
        this.a = zwVar;
        zwVar.setAdapter(new xm2(this, activity, un4Var, (byte) 0));
        zwVar.setLayoutManager(new l96(0, false));
        zwVar.setClipToPadding(false);
        zwVar.setVisibility(8);
        zwVar.setWillNotDraw(false);
        zwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(zwVar, n0f.c(56.0f, -1));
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
        zw zwVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            zwVar.invalidate();
            zwVar.setVisibility(z ? 0 : 8);
            return;
        }
        zwVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new lt1(this, (byte) 16));
        this.f.addListener(new a8((byte) 21, (Object) this, z));
        this.f.setInterpolator(n63.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(mkc mkcVar) {
        this.c = mkcVar;
    }

    public void setSelected(vm2 vm2Var) {
        this.b = vm2Var;
        ul.X3(this.a);
    }
}
