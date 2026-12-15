// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xs4 extends o61 implements qb4 {
    public final on0 m0;
    public final cyb n0;
    public boolean o0;

    public xs4(Context context, cyb cybVar) {
        super(cybVar, context, true);
        this.m0 = new on0(0, this, f73.h, 320L, true);
        this.n0 = cybVar;
        f();
        setOutlineProvider(lsc.b);
    }

    public final int m(int i) {
        cyb cybVar = this.n0;
        return cybVar != null ? cybVar.i(i) : gyb.v0(null, i, false);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.o0 = true;
        cyb cybVar = this.n0;
        boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * bm.M(1.0f));
        setColor(hp2.f(f3, m(gyb.X5), m(gyb.xi)));
        setTextColor(hp2.f(f3, m(gyb.k7), m(gyb.Bi)));
        if (Build.VERSION.SDK_INT >= 28) {
            if (a) {
                setOutlineAmbientShadowColor(553648127);
                setOutlineSpotShadowColor(553648127);
            } else {
                setOutlineAmbientShadowColor(1610612736);
                setOutlineSpotShadowColor(1610612736);
            }
        }
    }

    @Override // o61, zxb
    public final void updateColors() {
        super.updateColors();
        on0 on0Var = this.m0;
        if (on0Var == null || !this.o0) {
            return;
        }
        try {
            float f = on0Var.e;
            int f2 = hp2.f(f, m(gyb.X5), m(gyb.xi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(hp2.f(f, m(gyb.k7), m(gyb.Bi)));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
