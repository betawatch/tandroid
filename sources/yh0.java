// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh0 implements cu5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // cu5
    public final void a(xwb xwbVar, RectF rectF) {
        byte b = this.a;
        xwbVar.b = true;
    }

    @Override // cu5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        float f;
        Canvas canvas2 = canvas;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                cfa cfaVar = (cfa) obj2;
                um0.a(cfaVar, canvas2, rectF3, cfaVar, (FrameLayout) obj);
                break;
            case 1:
                bn9 bn9Var = (bn9) obj2;
                um0.a(bn9Var, canvas2, rectF3, bn9Var, (FrameLayout) obj);
                break;
            case 2:
                ((xu0) obj2).f.d(canvas2, rectF3, (ge) obj);
                break;
            case 3:
                ((c91) obj2).f0.d(canvas2, rectF3, (xh0) obj);
                break;
            case 4:
                bd3 bd3Var = (bd3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = bd3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bd3Var.a.getChildAt(i);
                    if (childAt instanceof bn9) {
                        bn9 bn9Var2 = (bn9) childAt;
                        um0.a(bn9Var2, canvas2, rectF3, bn9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((yp5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((uy6) obj2).V.x(canvas2, rectF3, (la6) obj);
                break;
            case 7:
                pz7 pz7Var = (pz7) obj2;
                la6 la6Var = (la6) obj;
                lz7[] lz7VarArr = pz7Var.b;
                int length = lz7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    lz7 lz7Var = lz7VarArr[i2];
                    kz7 kz7Var = lz7Var.g;
                    if (kz7Var != null && kz7Var.K && kz7Var.getVisibility() == 0 && kz7Var.getAlpha() > 0.0f) {
                        float alpha = kz7Var.getAlpha();
                        if (lz7Var != lz7VarArr[2]) {
                            if (pz7Var.x.getVisibility() == 0 && pz7Var.x.getAlpha() > 0.0f) {
                                alpha *= pz7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        um0.b(kz7Var, canvas2, rectF2, kz7Var, la6Var, (int) (Math.min(1.0f, alpha) * 255.0f));
                        i2++;
                        rectF3 = rectF2;
                    }
                    rectF2 = rectF3;
                    i2++;
                    rectF3 = rectF2;
                }
                break;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                f2d f2dVar = (f2d) obj;
                RectF rectF4 = ProfileActivity.v7;
                i89 i89Var = profileActivity.J5;
                Paint paint = profileActivity.p7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float n2 = profileActivity.n2();
                if (n2 > 0.0f) {
                    i89Var.a(canvas2, n2);
                }
                s59 s59Var = profileActivity.R;
                float f2 = (s59Var == null || s59Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.q6;
                if (f2 < 1.0f) {
                    h89 h89Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.v7;
                    if (s3d.c(h89Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        um0.a(new uc0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.g1, viewGroup);
                    }
                    u59 u59Var = profileActivity.a;
                    Objects.requireNonNull(u59Var);
                    f = 255.0f;
                    um0.a(new uc0(u59Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    f2dVar.e(canvas2, rectF3);
                } else {
                    f = 255.0f;
                }
                if (f2 > 0.0f) {
                    float y = f2 < 1.0f ? profileActivity.R.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    if (n2 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y));
                        i89Var.a(canvas2, f2);
                        canvas2.restore();
                    }
                    if (n2 < 1.0f) {
                        paint.setColor(j6c.u0(j6c.U6, profileActivity.D0));
                        paint.setAlpha((int) ((1.0f - n2) * f2 * f));
                        canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                        canvas2 = canvas;
                    }
                }
                profileActivity.R.x(canvas2, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas2, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas2, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas2, rectF3, viewGroup);
                break;
            case 9:
                ((fhb) obj2).Y.d(canvas2, rectF3, (agb) obj);
                break;
            default:
                ((c0c) obj2).Y.d(canvas2, rectF3, (agb) obj);
                break;
        }
    }
}
