// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh0 implements jk5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // jk5
    public final void b(lcb lcbVar, RectF rectF) {
        byte b = this.a;
        lcbVar.b = true;
    }

    @Override // jk5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                by9 by9Var = (by9) obj2;
                mm0.a(by9Var, canvas, rectF3, by9Var, (FrameLayout) obj);
                break;
            case 1:
                a89 a89Var = (a89) obj2;
                mm0.a(a89Var, canvas, rectF3, a89Var, (FrameLayout) obj);
                break;
            case 2:
                ((du0) obj2).f.d(canvas, rectF3, (df) obj);
                break;
            case 3:
                ((b81) obj2).f0.d(canvas, rectF3, (tf0) obj);
                break;
            case 4:
                i83 i83Var = (i83) obj2;
                c6 c6Var = (c6) obj;
                int childCount = i83Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = i83Var.a.getChildAt(i);
                    if (childAt instanceof a89) {
                        a89 a89Var2 = (a89) childAt;
                        mm0.a(a89Var2, canvas, rectF3, a89Var2, c6Var);
                    }
                }
                break;
            case 5:
                ((lg5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((do6) obj2).V.x(canvas, rectF3, (ks5) obj);
                break;
            case 7:
                eo7 eo7Var = (eo7) obj2;
                ks5 ks5Var = (ks5) obj;
                ao7[] ao7VarArr = eo7Var.b;
                int length = ao7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    ao7 ao7Var = ao7VarArr[i2];
                    zn7 zn7Var = ao7Var.h;
                    if (zn7Var != null && zn7Var.K && zn7Var.getVisibility() == 0 && zn7Var.getAlpha() > 0.0f) {
                        float alpha = zn7Var.getAlpha();
                        if (ao7Var != ao7VarArr[2]) {
                            if (eo7Var.x.getVisibility() == 0 && eo7Var.x.getAlpha() > 0.0f) {
                                alpha *= eo7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        mm0.b(zn7Var, canvas, rectF2, zn7Var, ks5Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                hqf hqfVar = (hqf) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                as8 as8Var = profileActivity.R;
                float f = (as8Var == null || as8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.i6;
                if (f < 1.0f) {
                    du8 du8Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (vrf.c(du8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        mm0.a(new wc0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    cs8 cs8Var = profileActivity.a;
                    Objects.requireNonNull(cs8Var);
                    mm0.a(new wc0(cs8Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    hqfVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.R.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(eve.u0(eve.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((oxa) obj2).Y.d(canvas, rectF3, (nwa) obj);
                break;
            case 10:
                ((epe) obj2).Y.d(canvas, rectF3, (nwa) obj);
                break;
            case 11:
                b3g b3gVar = (b3g) obj2;
                mm0.a(new wc0(b3gVar, (byte) 14), canvas, rectF3, b3gVar.w, (FrameLayout) obj);
                break;
            default:
                q3g q3gVar = (q3g) obj2;
                mm0.a(new wc0(q3gVar, (byte) 15), canvas, rectF3, q3gVar.r, (FrameLayout) obj);
                break;
        }
    }
}
