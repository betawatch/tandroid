// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi0 implements jv5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yi0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // jv5
    public final void a(zyb zybVar, RectF rectF) {
        byte b = this.a;
        zybVar.b = true;
    }

    @Override // jv5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                sga sgaVar = (sga) obj2;
                vn0.a(sgaVar, canvas, rectF3, sgaVar, (FrameLayout) obj);
                break;
            case 1:
                uo9 uo9Var = (uo9) obj2;
                vn0.a(uo9Var, canvas, rectF3, uo9Var, (FrameLayout) obj);
                break;
            case 2:
                ((wv0) obj2).f.d(canvas, rectF3, (gf) obj);
                break;
            case 3:
                ((da1) obj2).f0.d(canvas, rectF3, (wg0) obj);
                break;
            case 4:
                fe3 fe3Var = (fe3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = fe3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = fe3Var.a.getChildAt(i);
                    if (childAt instanceof uo9) {
                        uo9 uo9Var2 = (uo9) childAt;
                        vn0.a(uo9Var2, canvas, rectF3, uo9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((fr5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((f07) obj2).V.x(canvas, rectF3, (if6) obj);
                break;
            case 7:
                c18 c18Var = (c18) obj2;
                if6 if6Var = (if6) obj;
                y08[] y08VarArr = c18Var.b;
                int length = y08VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    y08 y08Var = y08VarArr[i2];
                    x08 x08Var = y08Var.h;
                    if (x08Var != null && x08Var.K && x08Var.getVisibility() == 0 && x08Var.getAlpha() > 0.0f) {
                        float alpha = x08Var.getAlpha();
                        if (y08Var != y08VarArr[2]) {
                            if (c18Var.x.getVisibility() == 0 && c18Var.x.getAlpha() > 0.0f) {
                                alpha *= c18Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        vn0.b(x08Var, canvas, rectF2, x08Var, if6Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                p4d p4dVar = (p4d) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                f79 f79Var = profileActivity.R;
                float f = (f79Var == null || f79Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.i6;
                if (f < 1.0f) {
                    t99 t99Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (c6d.c(t99Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        vn0.a(new ud0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    h79 h79Var = profileActivity.a;
                    Objects.requireNonNull(h79Var);
                    vn0.a(new ud0(h79Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    p4dVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.R.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(l8c.u0(l8c.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((djb) obj2).Y.d(canvas, rectF3, (yhb) obj);
                break;
            case 10:
                ((d2c) obj2).Y.d(canvas, rectF3, (yhb) obj);
                break;
            case 11:
                thd thdVar = (thd) obj2;
                vn0.a(new ud0(thdVar, (byte) 14), canvas, rectF3, thdVar.w, (FrameLayout) obj);
                break;
            default:
                jid jidVar = (jid) obj2;
                vn0.a(new ud0(jidVar, (byte) 15), canvas, rectF3, jidVar.r, (FrameLayout) obj);
                break;
        }
    }
}
