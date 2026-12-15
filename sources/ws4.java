// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ws4 extends o61 implements pb4 {
    public final on0 m0;
    public final yxb n0;
    public boolean o0;

    public ws4(Context context, yxb yxbVar) {
        super(yxbVar, context, true);
        this.m0 = new on0(0, this, f73.h, 320L, true);
        this.n0 = yxbVar;
        f();
        setOutlineProvider(hsc.b);
    }

    public final int m(int i) {
        yxb yxbVar = this.n0;
        return yxbVar != null ? yxbVar.i(i) : cyb.v0(null, i, false);
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.o0 = true;
        yxb yxbVar = this.n0;
        boolean a = yxbVar != null ? yxbVar.a() : cyb.I.o();
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * bm.M(1.0f));
        setColor(hp2.f(f3, m(cyb.X5), m(cyb.xi)));
        setTextColor(hp2.f(f3, m(cyb.k7), m(cyb.Bi)));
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

    @Override // o61, vxb
    public final void updateColors() {
        super.updateColors();
        on0 on0Var = this.m0;
        if (on0Var == null || !this.o0) {
            return;
        }
        try {
            float f = on0Var.e;
            int f2 = hp2.f(f, m(cyb.X5), m(cyb.xi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(hp2.f(f, m(cyb.k7), m(cyb.Bi)));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
