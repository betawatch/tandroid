// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zf2 {
    public final vf2 a;
    public int b;
    public qn2 c;
    public String d;
    public b3f e;
    public Drawable f;
    public int g = -1;

    public zf2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    public final void a(Canvas canvas) {
        vf2 vf2Var = this.a;
        jf2 jf2Var = vf2Var.X0;
        fa7 fa7Var = vf2Var.rc;
        Drawable drawable = (Drawable) fa7Var.d;
        if (drawable == null) {
            drawable = w50.e((Context) fa7Var.b, R.drawable.map_pin);
            fa7Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) wr1.x(jf2Var.Q0, intrinsicWidth, 2.0f, jf2Var.O0);
        int interpolation = (int) ((((jf2Var.R0 / 2.0f) - intrinsicHeight) + jf2Var.P0) - ((1.0f - c93.k.getInterpolation(jf2Var.l1)) * an.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, jf2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (jf2Var.l1 < 1.0f) {
            vf2Var.invalidate();
        }
    }

    public final void b(Canvas canvas) {
        float f;
        float f2;
        String C;
        float abs;
        float f3;
        float f4;
        RectF rectF;
        float f5;
        vf2 vf2Var;
        ImageReceiver imageReceiver;
        cg2 cg2Var;
        float f6;
        vf2 vf2Var2 = this.a;
        int i = vf2Var2.g6;
        ImageReceiver imageReceiver2 = vf2Var2.N7;
        cg2 cg2Var2 = vf2Var2.Hb;
        RectF rectF2 = vf2Var2.i4;
        jf2 jf2Var = vf2Var2.X0;
        if (vf2Var2.k3 != null) {
            if (vf2Var2.W5.a4()) {
                fqd.B2.setColor(fqd.u0(fqd.Qc, vf2Var2.pc));
                fqd.C2.setColor(fqd.u0(vf2Var2.K2() ? fqd.wc : fqd.vc, vf2Var2.pc));
            } else {
                fqd.B2.setColor(fqd.u0(fqd.Pc, vf2Var2.pc));
                fqd.C2.setColor(fqd.u0(vf2Var2.K2() ? fqd.ue : fqd.te, vf2Var2.pc));
            }
            if (!(hh7.r1(vf2Var2.W5.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                canvas.save();
                canvas.translate(jf2Var.O0 + an.M(6.0f), jf2Var.w() + an.M(8.0f));
                vf2Var2.k3.draw(canvas);
                if (vf2Var2.D3 != null) {
                    canvas.translate(0.0f, an.M(21.0f));
                    vf2Var2.D3.draw(canvas);
                }
                canvas.restore();
                return;
            }
            int w = (int) (jf2Var.w() + an.M(30.0f));
            if (!vf2Var2.n3 || cg2Var2.j) {
                vf2Var2.ba = true;
                StaticLayout staticLayout = vf2Var2.k3;
                StaticLayout staticLayout2 = vf2Var2.D3;
                boolean z = false;
                if (cg2Var2.j) {
                    float f7 = cg2Var2.m;
                    String str = cg2Var2.l;
                    staticLayout = cg2Var2.n;
                    staticLayout2 = cg2Var2.o;
                    f = 255.0f;
                    abs = f7;
                    f3 = 1.0f - cg2Var2.N1;
                    C = str;
                    f2 = 2.0f;
                } else {
                    f = 255.0f;
                    if (hh7.r1(vf2Var2.W5.k).period == Integer.MAX_VALUE) {
                        C = "";
                        f3 = 1.0f;
                        abs = 1.0f;
                        f2 = 2.0f;
                        z = true;
                    } else {
                        f2 = 2.0f;
                        C = oo6.C(Math.abs(hh7.r1(vf2Var2.W5.k).period - (ConnectionsManager.getInstance(i).getCurrentTime() - vf2Var2.W5.k.date)));
                        abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i).getCurrentTime() - vf2Var2.W5.k.date) / hh7.r1(vf2Var2.W5.k).period);
                        f3 = 1.0f;
                    }
                }
                f4 = 1.0f;
                float f8 = f3;
                rectF2.set(jf2Var.v() - an.M(43.0f), w - an.M(15.0f), jf2Var.v() - an.M(13.0f), an.M(15.0f) + w);
                if (vf2Var2.W5.a4()) {
                    Paint paint = fqd.f2;
                    int i2 = fqd.Gb;
                    paint.setColor(fqd.u0(i2, vf2Var2.pc));
                    fqd.z2.setColor(fqd.u0(i2, vf2Var2.pc));
                } else {
                    Paint paint2 = fqd.f2;
                    int i3 = fqd.od;
                    paint2.setColor(fqd.u0(i3, vf2Var2.pc));
                    fqd.z2.setColor(fqd.u0(i3, vf2Var2.pc));
                }
                int alpha = fqd.B2.getAlpha();
                int alpha2 = fqd.C2.getAlpha();
                int alpha3 = fqd.z2.getAlpha();
                if (f8 != 1.0f) {
                    f5 = 50.0f;
                    rectF = rectF2;
                    fqd.B2.setAlpha((int) (alpha * f8));
                    fqd.C2.setAlpha((int) (alpha2 * f8));
                    fqd.z2.setAlpha((int) (alpha3 * f8));
                    canvas.save();
                    canvas.translate(0.0f, (-an.M(50.0f)) * cg2Var2.N1);
                } else {
                    rectF = rectF2;
                    f5 = 50.0f;
                }
                fqd.f2.setAlpha((int) (f8 * f5));
                StaticLayout staticLayout3 = staticLayout;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), an.M(15.0f), fqd.f2);
                fqd.f2.setAlpha((int) (f8 * f));
                StaticLayout staticLayout4 = staticLayout2;
                vf2Var = vf2Var2;
                imageReceiver = imageReceiver2;
                RectF rectF3 = rectF;
                canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, fqd.f2);
                if (z) {
                    if (this.f == null) {
                        this.f = vf2Var.getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
                    }
                    if (fqd.z2.getColor() != this.g) {
                        Drawable drawable = this.f;
                        int color = fqd.z2.getColor();
                        this.g = color;
                        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                    }
                    cg2Var = cg2Var2;
                    f6 = abs;
                    this.f.setBounds(wr1.z(2, (int) rectF3.centerX(), this.f), wr1.y(2, (int) rectF3.centerY(), this.f), wr1.w(2, (int) rectF3.centerX(), this.f), wr1.j(2, (int) rectF3.centerY(), this.f));
                    this.f.draw(canvas);
                } else {
                    cg2Var = cg2Var2;
                    f6 = abs;
                    float measureText = fqd.z2.measureText(C);
                    int length = C.length();
                    float f9 = length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f;
                    canvas.save();
                    canvas.scale(f9, f9, rectF3.centerX(), rectF3.centerY());
                    canvas.drawText(C, rectF3.centerX() - (measureText / f2), an.M(4.0f) + w, fqd.z2);
                    canvas.restore();
                }
                if (staticLayout3 != null && staticLayout4 != null) {
                    canvas.save();
                    canvas.translate(jf2Var.O0 + an.M(10.0f), jf2Var.w() + an.M(10.0f));
                    staticLayout3.draw(canvas);
                    canvas.translate(0.0f, an.M(23.0f));
                    staticLayout4.draw(canvas);
                    canvas.restore();
                }
                if (f8 != 1.0f) {
                    fqd.B2.setAlpha(alpha);
                    fqd.C2.setAlpha(alpha2);
                    fqd.z2.setAlpha(alpha3);
                    canvas.restore();
                }
                cg2 cg2Var3 = cg2Var;
                cg2Var3.m = f6;
                cg2Var3.l = C;
                cg2Var3.n = staticLayout3;
                cg2Var3.o = staticLayout4;
            } else {
                cg2Var2.l = null;
                cg2Var2.n = null;
                cg2Var2.o = null;
                vf2Var = vf2Var2;
                imageReceiver = imageReceiver2;
                f4 = 1.0f;
                f2 = 2.0f;
                f = 255.0f;
            }
            float f10 = jf2Var.F() ? f4 : jf2Var.l1;
            if (f10 > 0.0f) {
                if (jf2Var.D() || jf2Var.F()) {
                    int M = (int) (((jf2Var.Q0 / f2) + jf2Var.O0) - an.M(31.0f));
                    int M2 = (int) ((((jf2Var.R0 / f2) + jf2Var.P0) - an.M(38.0f)) - ((f4 - c93.k.getInterpolation(f10)) * an.M(16.0f)));
                    fa7 fa7Var = vf2Var.rc;
                    Drawable drawable2 = (Drawable) fa7Var.c;
                    if (drawable2 == null) {
                        drawable2 = w50.e((Context) fa7Var.b, R.drawable.livepin);
                        fa7Var.c = drawable2;
                    }
                    ai0.o(M, M2, drawable2);
                    float f11 = f10 * 5.0f;
                    drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                    drawable2.draw(canvas);
                    ImageReceiver imageReceiver3 = imageReceiver;
                    imageReceiver3.h0(an.M(5.0f) + M, an.M(5.0f) + M2, an.M(52.0f), an.M(52.0f));
                    imageReceiver3.setAlpha(Math.min(1.0f, f11));
                    imageReceiver3.g(canvas);
                }
            }
        }
    }
}
