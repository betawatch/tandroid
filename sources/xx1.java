// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class xx1 extends FrameLayout implements zf4, ypd {
    public static final int[] M = {R.drawable.msg_search, R.drawable.input_gift_s, R.drawable.input_message, R.drawable.msg_help, R.drawable.msg_help};
    public static final int[] N = {0};
    public static final int[] O = {1, 2, 3, 4};
    public static final RectF P = new RectF();
    public float H;
    public float I;
    public float J;
    public final Paint K;
    public int L;
    public final rz[] a;
    public final View.OnClickListener[] b;
    public final ao1[] c;
    public wx1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final bqd h;
    public final go0 n;
    public final wn0 r;
    public boolean s;
    public eo0 w;
    public final bp0 x;
    public final bp0 y;

    public xx1(Context context, bqd bqdVar, wn0 wn0Var, go0 go0Var) {
        super(context);
        this.a = new rz[5];
        this.b = new View.OnClickListener[5];
        this.c = new ao1[5];
        this.f = new HashSet();
        c93 c93Var = c93.h;
        this.x = new bp0(99, this, c93Var, 320L, false);
        this.y = new bp0(100, this, c93Var, 320L, false);
        this.K = new Paint(1);
        this.L = 0;
        this.n = go0Var;
        this.r = wn0Var;
        this.h = bqdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        float M2 = an.M(22.0f);
        sk skVar = ume.a;
        frameLayout.setOutlineProvider(new sme(0, M2));
        addView(frameLayout, hyg.e(-1, 44, 16));
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 99) {
            invalidate();
            return;
        }
        if (i == 100) {
            a();
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            rz[] rzVarArr = this.a;
            if (i2 >= rzVarArr.length || rzVarArr[i2] == null || i3 != 1) {
                return;
            }
            b(true);
            a();
            invalidate();
        }
    }

    public final void a() {
        int[] iArr;
        float f = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        rz[] rzVarArr = this.a;
        for (rz rzVar : rzVarArr) {
            if (rzVar != null) {
                tx1 tx1Var = (tx1) rzVar.c;
                float f2 = ((bp0) rzVar.d).e * this.H;
                tx1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                tx1Var.setAlpha(f2);
                tx1Var.setScaleX(an.V1(0.4f, 1.0f, f2));
                tx1Var.setScaleY(an.V1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = N;
        rz rzVar2 = rzVarArr[iArr2[0]];
        if (rzVar2 != null) {
            float M2 = ((bp0) rzVar2.d).e * an.M(54.0f);
            ((tx1) rzVar2.c).setTranslationX(an.M(1.0f) + this.I);
            this.I += M2;
        }
        int i = 0;
        while (true) {
            iArr = O;
            if (i >= 4) {
                break;
            }
            rz rzVar3 = rzVarArr[iArr[i]];
            if (rzVar3 != null) {
                tx1 tx1Var2 = (tx1) rzVar3.c;
                float M3 = ((bp0) rzVar3.d).e * an.M(54.0f);
                tx1Var2.setTranslationX(((getMeasuredWidth() - tx1Var2.getMeasuredWidth()) - an.M(1.0f)) - this.J);
                this.J += M3;
            }
            i++;
        }
        if (this.H < 1.0f) {
            rz rzVar4 = rzVarArr[iArr2[0]];
            if (rzVar4 != null) {
                tx1 tx1Var3 = (tx1) rzVar4.c;
                tx1Var3.setTranslationX(tx1Var3.getTranslationX() - ((1.0f - this.H) * this.I));
            }
            for (int i2 = 0; i2 < 4; i2++) {
                rz rzVar5 = rzVarArr[iArr[i2]];
                if (rzVar5 != null) {
                    tx1 tx1Var4 = (tx1) rzVar5.c;
                    tx1Var4.setTranslationX(((1.0f - this.H) * this.J) + tx1Var4.getTranslationX());
                }
            }
            float f3 = this.I;
            float f4 = this.H;
            this.I = f3 * f4;
            this.J *= f4;
        }
        float f5 = this.y.e;
        if (f5 > 0.0f && getMeasuredWidth() > 0) {
            float measuredWidth = getMeasuredWidth();
            for (int i3 = 0; i3 < getContainer().getChildCount(); i3++) {
                if (this.f.contains(getContainer().getChildAt(i3))) {
                    measuredWidth = Math.min(measuredWidth, r4.getLeft());
                    f = Math.max(f, r4.getRight());
                }
            }
            if (measuredWidth > f) {
                f = (measuredWidth + f) / 2.0f;
                measuredWidth = f;
            }
            this.I = an.V1(this.I, measuredWidth - an.M(3.33f), f5);
            this.J = an.V1(this.J, (getMeasuredWidth() - f) - an.M(17.66f), f5);
        }
        wx1 wx1Var = this.d;
        if (wx1Var != null) {
            float f6 = this.I;
            float f7 = this.J;
            vd2 vd2Var = ((ao1) wx1Var).b.Y;
            vd2Var.J = f6;
            vd2Var.K = f7;
            vd2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = an.M(7.0f);
        int M3 = an.M(7.0f);
        int i = N[0];
        rz[] rzVarArr = this.a;
        rz rzVar = rzVarArr[i];
        if (rzVar != null) {
            M2 += Math.round(((bp0) rzVar.d).e * an.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            rz rzVar2 = rzVarArr[O[i2]];
            if (rzVar2 != null) {
                M3 = Math.round(((bp0) rzVar2.d).e * an.M(54.0f)) + M3;
            }
        }
        FrameLayout frameLayout = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        if (marginLayoutParams.leftMargin == M2 && marginLayoutParams.rightMargin == M3) {
            return;
        }
        marginLayoutParams.leftMargin = M2;
        marginLayoutParams.rightMargin = M3;
        if (z) {
            frameLayout.requestLayout();
        }
    }

    public final void c(int i, boolean z, boolean z2) {
        if (i >= 0) {
            rz[] rzVarArr = this.a;
            if (i < rzVarArr.length) {
                if (rzVarArr[i] == null) {
                    if (!z) {
                        return;
                    }
                    byte b = 1;
                    bp0 bp0Var = new bp0((i << 16) | 1, this, c93.h, 300L, false);
                    tx1 d = tx1.d(getContext(), this.n, this.r, this.h, M[i], 48);
                    if (i == 1) {
                        d.setContentDescription(oo6.M0(2131746301, null));
                    } else if (i == 2) {
                        d.setContentDescription(oo6.M0(2131752266, null));
                    } else if (i == 0) {
                        d.setContentDescription(oo6.M0(2131745398, null));
                    } else if (i == 3) {
                        d.setContentDescription(oo6.M0(2131752823, null));
                    }
                    y4h.b(d, 0.13f, 2.0f);
                    d.setVisibility(8);
                    d.setOnClickListener(new lb(this, i, b));
                    addView(d, hyg.c(56.0f, 56));
                    rzVarArr[i] = new rz(d, bp0Var);
                    a();
                }
                ((bp0) rzVarArr[i].d).a(z, z2);
            }
        }
    }

    public final void d(boolean z) {
        boolean z2 = false;
        z2 = false;
        if (getVisibility() == 0 && getContainer().getVisibility() == 0) {
            boolean z3 = false;
            for (int i = 0; i < getContainer().getChildCount(); i++) {
                View childAt = getContainer().getChildAt(i);
                if (this.f.contains(childAt) && childAt.getVisibility() == 0) {
                    z3 = true;
                }
            }
            z2 = z3;
        }
        this.y.a(z2, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i = (int) (this.H * 255.0f * this.x.e);
        if (i > 0 && !this.s) {
            float M2 = this.I + an.M(10.0f);
            float M3 = an.M(9.0f);
            float measuredWidth = (getMeasuredWidth() - an.M(10.0f)) - this.J;
            float measuredHeight = getMeasuredHeight() - an.M(9.0f);
            RectF rectF = P;
            rectF.set(M2, M3, measuredWidth, measuredHeight);
            int i2 = this.L;
            Paint paint = this.K;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, an.M(19.0f), an.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            float M2 = this.I + an.M(1.0f);
            float measuredWidth = (getMeasuredWidth() - an.M(1.0f)) - this.J;
            float measuredHeight = getMeasuredHeight();
            RectF rectF = P;
            rectF.set(M2, 0.0f, measuredWidth, measuredHeight);
            Rect rect = an.Q;
            rectF.round(rect);
            this.w.setBounds(rect);
            this.w.draw(canvas);
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // zf4
    public final void e0(float f, int i) {
        rz rzVar;
        ls5 ls5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            rz[] rzVarArr = this.a;
            if (i2 >= rzVarArr.length || (rzVar = rzVarArr[i2]) == null) {
                return;
            }
            final byte b = 1;
            if (i3 == 1 && ((bp0) rzVar.d).f) {
                ao1 ao1Var = this.c[i2];
                if (ao1Var != null) {
                    final tx1 tx1Var = (tx1) rzVar.c;
                    boolean z = rzVar.b;
                    byte b2 = ao1Var.a;
                    final qx1 qx1Var = ao1Var.b;
                    switch (b2) {
                        case 27:
                            if (qx1Var.c1 == null && !z && (((ls5Var = qx1Var.e1) == null || !ls5Var.c0) && ns5.h.c())) {
                                final byte b3 = 0;
                                an.i3(new Runnable() { // from class: zn1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        tx1 tx1Var2 = tx1Var;
                                        qx1 qx1Var2 = qx1Var;
                                        switch (b4) {
                                            case 0:
                                                if (qx1Var2.getParentActivity() != null) {
                                                    float f2 = qx1Var2.w.f(2).d / an.p;
                                                    float width = ((tx1Var2.getWidth() / 2.0f) + (qx1Var2.q1.getWidth() - (tx1Var2.getX() + tx1Var2.getWidth()))) / an.p;
                                                    ls5 ls5Var2 = new ls5(qx1Var2.getParentActivity(), 3);
                                                    qx1Var2.c1 = ls5Var2;
                                                    ls5Var2.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    qx1Var2.c1.l(qx1Var2.P, null);
                                                    qx1Var2.c1.r(false);
                                                    qx1Var2.c1.v(oo6.M0(2131750129, null));
                                                    qx1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    qx1Var2.q1.addView(qx1Var2.c1, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ls5 ls5Var3 = qx1Var2.c1;
                                                    ls5Var3.u0 = new qo1(qx1Var2, (byte) 20);
                                                    ls5Var3.y();
                                                    ns5.h.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (qx1Var2.getParentActivity() != null) {
                                                    float f3 = qx1Var2.w.f(2).d / an.p;
                                                    float width2 = ((tx1Var2.getWidth() / 2.0f) + (qx1Var2.q1.getWidth() - (tx1Var2.getX() + tx1Var2.getWidth()))) / an.p;
                                                    ls5 ls5Var4 = new ls5(qx1Var2.getParentActivity(), 3);
                                                    qx1Var2.e1 = ls5Var4;
                                                    ls5Var4.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    qx1Var2.e1.l(qx1Var2.P, null);
                                                    qx1Var2.e1.r(false);
                                                    qx1Var2.e1.w(oo6.M0(2131743873, null), true);
                                                    qx1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    qx1Var2.q1.addView(qx1Var2.e1, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ls5 ls5Var5 = qx1Var2.e1;
                                                    ls5Var5.u0 = new qo1(qx1Var2, (byte) 29);
                                                    ls5Var5.y();
                                                    ns5.f.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                        default:
                            if (qx1Var.e1 == null && !z && ns5.f.c()) {
                                an.i3(new Runnable() { // from class: zn1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b;
                                        tx1 tx1Var2 = tx1Var;
                                        qx1 qx1Var2 = qx1Var;
                                        switch (b4) {
                                            case 0:
                                                if (qx1Var2.getParentActivity() != null) {
                                                    float f2 = qx1Var2.w.f(2).d / an.p;
                                                    float width = ((tx1Var2.getWidth() / 2.0f) + (qx1Var2.q1.getWidth() - (tx1Var2.getX() + tx1Var2.getWidth()))) / an.p;
                                                    ls5 ls5Var2 = new ls5(qx1Var2.getParentActivity(), 3);
                                                    qx1Var2.c1 = ls5Var2;
                                                    ls5Var2.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    qx1Var2.c1.l(qx1Var2.P, null);
                                                    qx1Var2.c1.r(false);
                                                    qx1Var2.c1.v(oo6.M0(2131750129, null));
                                                    qx1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    qx1Var2.q1.addView(qx1Var2.c1, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ls5 ls5Var3 = qx1Var2.c1;
                                                    ls5Var3.u0 = new qo1(qx1Var2, (byte) 20);
                                                    ls5Var3.y();
                                                    ns5.h.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (qx1Var2.getParentActivity() != null) {
                                                    float f3 = qx1Var2.w.f(2).d / an.p;
                                                    float width2 = ((tx1Var2.getWidth() / 2.0f) + (qx1Var2.q1.getWidth() - (tx1Var2.getX() + tx1Var2.getWidth()))) / an.p;
                                                    ls5 ls5Var4 = new ls5(qx1Var2.getParentActivity(), 3);
                                                    qx1Var2.e1 = ls5Var4;
                                                    ls5Var4.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    qx1Var2.e1.l(qx1Var2.P, null);
                                                    qx1Var2.e1.r(false);
                                                    qx1Var2.e1.w(oo6.M0(2131743873, null), true);
                                                    qx1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    qx1Var2.q1.addView(qx1Var2.e1, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ls5 ls5Var5 = qx1Var2.e1;
                                                    ls5Var5.u0 = new qo1(qx1Var2, (byte) 29);
                                                    ls5Var5.y();
                                                    ns5.f.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                    }
                }
                rzVar.b = true;
            }
        }
    }

    public FrameLayout getContainer() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        b(false);
        super.onMeasure(i, i2);
        a();
    }

    public void setAccentColor(int i) {
        this.L = i;
    }

    public void setCenterMenuVisible(boolean z) {
        this.s = z;
        this.e.setAlpha(z ? 0.0f : 1.0f);
        invalidate();
    }

    public void setOnButtonsTotalWidthChanged(wx1 wx1Var) {
        this.d = wx1Var;
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.H != f) {
            this.H = f;
            a();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        d(false);
    }

    @Override // ypd
    public final void updateColors() {
        for (rz rzVar : this.a) {
            if (rzVar != null) {
                ((tx1) rzVar.c).updateColors();
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
