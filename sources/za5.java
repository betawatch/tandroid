// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class za5 {
    public final mob d;
    public final mob e;
    public final mob f;
    public tb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final ab5[] c = new ab5[4];
    public boolean h = true;
    public final mm i = new mm(new qm4(this, 28), 320, v43.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public za5() {
        int i = 0;
        while (true) {
            ab5[] ab5VarArr = this.c;
            if (i >= ab5VarArr.length) {
                this.a.setColor(xrb.w0(null, xrb.kh, false));
                this.d = new mob(xd6.M0(2131751778, null), 12.0f, hl.o());
                mob mobVar = new mob(xd6.M0(2131751776, null), 11.0f, null);
                mobVar.l(99);
                mobVar.o(hl.M(200.0f));
                mobVar.k(hl.M(2.66f));
                this.e = mobVar;
                this.f = new mob(xd6.M0(2131751777, null), 14.0f, hl.o());
                b(null);
                return;
            }
            ab5VarArr[i] = new ab5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        mob mobVar = this.d;
        mobVar.p = f - hl.M(132.0f);
        int f3 = fn2.f(f2, this.j, xrb.w0(null, xrb.kh, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = mobVar.j() + hl.M(86.0f) + hl.M(14.0f);
        float M = hl.M(28.0f);
        float M2 = hl.M(232.0f);
        float h = this.e.h() + hl.M(54.0f) + hl.M(50.0f);
        float S1 = hl.S1(j, M2, f2);
        float S12 = hl.S1(M, h, f2);
        float V1 = hl.V1(f2, hl.M(14.0f), hl.M(16.0f));
        RectF rectF = hl.P;
        rectF.set((f - S1) / 2.0f, 0.0f, (f + S1) / 2.0f, S12);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = hl.M(18.0f);
        int M4 = hl.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = hl.M(10.0f) + hl.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, hl.M(10.0f) + hl.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - hl.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + hl.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + hl.M(27.33f)) - f10), f9 + f10, M7);
        hl.b2(f2, rectF2, rectF3, rectF3);
        ab5[] ab5VarArr = this.c;
        boolean b = ab5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((hl.M(10.0f) + (hl.M(27.0f) + ((int) rectF.left))) - f4, f5, hl.M(10.0f) + hl.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + hl.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + hl.M(27.33f) + f10));
        hl.b2(f2, rectF2, rectF3, rectF3);
        if (ab5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        mobVar.c(f7 - (mobVar.j() / 2.0f), M / 2.0f, hl.S1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((hl.M(10.0f) + (((int) rectF.right) - hl.M(47.0f))) - f4, f5, hl.M(10.0f) + (((int) rectF.right) - hl.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + hl.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + hl.M(27.33f) + f10));
        hl.b2(f2, rectF2, rectF3, rectF3);
        if (ab5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((hl.M(10.0f) + (((int) rectF.right) - hl.M(27.0f))) - f4, f5, hl.M(10.0f) + (((int) rectF.right) - hl.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + hl.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + hl.M(27.33f) + f10));
        hl.b2(f2, rectF2, rectF3, rectF3);
        boolean z2 = ab5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(hl.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), hl.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - hl.M(40.0f), rectF.right, hl.M(0.66f) + (h - hl.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - hl.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            ab5 ab5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            rb2 rb2Var = ab5Var.k;
            boolean z = ab5Var.f;
            ab5Var.f = str != null;
            if (str != null && (ab5Var.d == null || !TextUtils.equals(ab5Var.l, str))) {
                wl wlVar = ab5Var.d;
                if (wlVar != null) {
                    wlVar.n(rb2Var);
                }
                ab5Var.c = bw3.g(str);
                int k = wec.k();
                wl wlVar2 = new wl();
                wlVar2.l = 1.0f;
                wlVar2.n = null;
                wlVar2.o = null;
                wlVar2.g = 21;
                wlVar2.h = k;
                wlVar2.x();
                wl.w();
                ab5Var.d = wlVar2;
                ab5Var.l = str;
                wlVar2.q(str);
                ab5Var.c();
                if (ab5Var.j) {
                    ab5Var.d.a(rb2Var);
                }
            }
            if (ab5Var.f && !z) {
                ab5Var.e = false;
            }
        }
        tb tbVar = this.g;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }
}
