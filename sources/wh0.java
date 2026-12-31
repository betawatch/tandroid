// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements hm5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // hm5
    public final void a(thb thbVar, RectF rectF) {
        byte b = this.a;
        thbVar.b = true;
    }

    @Override // hm5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                l2a l2aVar = (l2a) obj2;
                pm0.a(l2aVar, canvas, rectF3, l2aVar, (FrameLayout) obj);
                break;
            case 1:
                rb9 rb9Var = (rb9) obj2;
                pm0.a(rb9Var, canvas, rectF3, rb9Var, (FrameLayout) obj);
                break;
            case 2:
                ((gu0) obj2).f.d(canvas, rectF3, (df) obj);
                break;
            case 3:
                ((h81) obj2).f0.d(canvas, rectF3, (uf0) obj);
                break;
            case 4:
                n93 n93Var = (n93) obj2;
                c6 c6Var = (c6) obj;
                int childCount = n93Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = n93Var.a.getChildAt(i);
                    if (childAt instanceof rb9) {
                        rb9 rb9Var2 = (rb9) childAt;
                        pm0.a(rb9Var2, canvas, rectF3, rb9Var2, c6Var);
                    }
                }
                break;
            case 5:
                ((hi5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((jq6) obj2).V.x(canvas, rectF3, (ju5) obj);
                break;
            case 7:
                rq7 rq7Var = (rq7) obj2;
                ju5 ju5Var = (ju5) obj;
                nq7[] nq7VarArr = rq7Var.b;
                int length = nq7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    nq7 nq7Var = nq7VarArr[i2];
                    mq7 mq7Var = nq7Var.h;
                    if (mq7Var != null && mq7Var.K && mq7Var.getVisibility() == 0 && mq7Var.getAlpha() > 0.0f) {
                        float alpha = mq7Var.getAlpha();
                        if (nq7Var != nq7VarArr[2]) {
                            if (rq7Var.x.getVisibility() == 0 && rq7Var.x.getAlpha() > 0.0f) {
                                alpha *= rq7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        pm0.b(mq7Var, canvas, rectF2, mq7Var, ju5Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                iqf iqfVar = (iqf) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                dv8 dv8Var = profileActivity.R;
                float f = (dv8Var == null || dv8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.i6;
                if (f < 1.0f) {
                    jx8 jx8Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (xrf.c(jx8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        pm0.a(new xc0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    fv8 fv8Var = profileActivity.a;
                    Objects.requireNonNull(fv8Var);
                    pm0.a(new xc0(fv8Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    iqfVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.R.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(ave.u0(ave.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((n2b) obj2).Y.d(canvas, rectF3, (l1b) obj);
                break;
            case 10:
                ((zoe) obj2).Y.d(canvas, rectF3, (l1b) obj);
                break;
            case 11:
                e3g e3gVar = (e3g) obj2;
                pm0.a(new xc0(e3gVar, (byte) 14), canvas, rectF3, e3gVar.w, (FrameLayout) obj);
                break;
            default:
                t3g t3gVar = (t3g) obj2;
                pm0.a(new xc0(t3gVar, (byte) 15), canvas, rectF3, t3gVar.r, (FrameLayout) obj);
                break;
        }
    }
}
