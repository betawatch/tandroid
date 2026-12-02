// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yq4 extends o51 implements y94 {
    public final qm0 m0;
    public final atb n0;
    public boolean o0;

    public yq4(Context context, atb atbVar) {
        super(atbVar, context, true);
        this.m0 = new qm0(0, this, q53.h, 320L, true);
        this.n0 = atbVar;
        f();
        setOutlineProvider(fnc.b);
    }

    public final int m(int i) {
        atb atbVar = this.n0;
        return atbVar != null ? atbVar.i(i) : etb.w0(null, i, false);
    }

    @Override // o51, xsb
    public final void updateColors() {
        super.updateColors();
        qm0 qm0Var = this.m0;
        if (qm0Var == null || !this.o0) {
            return;
        }
        try {
            float f = qm0Var.e;
            int f2 = yn2.f(f, m(etb.d6), m(etb.Fi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(yn2.f(f, m(etb.q7), m(etb.Ji)));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.o0 = true;
        atb atbVar = this.n0;
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * gl.M(1.0f));
        setColor(yn2.f(f3, m(etb.d6), m(etb.Fi)));
        setTextColor(yn2.f(f3, m(etb.q7), m(etb.Ji)));
        if (Build.VERSION.SDK_INT >= 28) {
            if (b) {
                setOutlineAmbientShadowColor(553648127);
                setOutlineSpotShadowColor(553648127);
            } else {
                setOutlineAmbientShadowColor(1610612736);
                setOutlineSpotShadowColor(1610612736);
            }
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
