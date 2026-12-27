// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi0 implements yu5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vi0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // yu5
    public final void a(mxb mxbVar, RectF rectF) {
        byte b = this.a;
        mxbVar.b = true;
    }

    @Override // yu5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                mfa mfaVar = (mfa) obj2;
                rn0.a(mfaVar, canvas, rectF3, mfaVar, (FrameLayout) obj);
                break;
            case 1:
                pn9 pn9Var = (pn9) obj2;
                rn0.a(pn9Var, canvas, rectF3, pn9Var, (FrameLayout) obj);
                break;
            case 2:
                ((rv0) obj2).f.d(canvas, rectF3, (ff) obj);
                break;
            case 3:
                ((w91) obj2).f0.d(canvas, rectF3, (tg0) obj);
                break;
            case 4:
                wd3 wd3Var = (wd3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = wd3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = wd3Var.a.getChildAt(i);
                    if (childAt instanceof pn9) {
                        pn9 pn9Var2 = (pn9) childAt;
                        rn0.a(pn9Var2, canvas, rectF3, pn9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((uq5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((jz6) obj2).V.x(canvas, rectF3, (ye6) obj);
                break;
            case 7:
                k08 k08Var = (k08) obj2;
                ye6 ye6Var = (ye6) obj;
                g08[] g08VarArr = k08Var.b;
                int length = g08VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    g08 g08Var = g08VarArr[i2];
                    f08 f08Var = g08Var.h;
                    if (f08Var != null && f08Var.K && f08Var.getVisibility() == 0 && f08Var.getAlpha() > 0.0f) {
                        float alpha = f08Var.getAlpha();
                        if (g08Var != g08VarArr[2]) {
                            if (k08Var.x.getVisibility() == 0 && k08Var.x.getAlpha() > 0.0f) {
                                alpha *= k08Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        rn0.b(f08Var, canvas, rectF2, f08Var, ye6Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                gme gmeVar = (gme) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                b69 b69Var = profileActivity.R;
                float f = (b69Var == null || b69Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.i6;
                if (f < 1.0f) {
                    q89 q89Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (tne.c(q89Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        rn0.a(new sd0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    d69 d69Var = profileActivity.a;
                    Objects.requireNonNull(d69Var);
                    rn0.a(new sd0(d69Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    gmeVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.R.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(fqd.u0(fqd.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((xhb) obj2).Y.d(canvas, rectF3, (tgb) obj);
                break;
            case 10:
                ((zjd) obj2).Y.d(canvas, rectF3, (tgb) obj);
                break;
            case 11:
                nze nzeVar = (nze) obj2;
                rn0.a(new sd0(nzeVar, (byte) 14), canvas, rectF3, nzeVar.w, (FrameLayout) obj);
                break;
            default:
                c0f c0fVar = (c0f) obj2;
                rn0.a(new sd0(c0fVar, (byte) 15), canvas, rectF3, c0fVar.r, (FrameLayout) obj);
                break;
        }
    }
}
