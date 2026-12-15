// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z34 extends eu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ b44 S;

    public z34(b44 b44Var) {
        this.S = b44Var;
    }

    @Override // eu3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        b44 b44Var = this.S;
        o54 o54Var = b44Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || goa.o() == 0 || !ye6.e(16388);
        if (!z2) {
            boolean z3 = o54Var.v2 > 0 && SystemClock.elapsedRealtime() - o54Var.v2 < b44Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                x44 x44Var = (x44) this.P.get(i4);
                if (x44Var.h != 0.0f || x44Var.n != null || ((i3 = x44Var.a) > o54Var.t2 && i3 < o54Var.u2 && z3)) {
                    break;
                }
            }
        }
        z = z2;
        if (!z) {
            super.a(canvas, j, i, i2, 1.0f);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, 1.0f);
        k();
    }

    @Override // eu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            x44 x44Var = (x44) arrayList.get(i);
            qm qmVar = x44Var.b;
            if (qmVar != null) {
                ut5 ut5Var = x44Var.f[this.L];
                hm hmVar = qmVar.k;
                if (hmVar != null) {
                    hmVar.setAlpha(qmVar.l);
                    qmVar.k.h(canvas, ut5Var);
                }
            }
            i++;
        }
    }

    @Override // eu3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        qm qmVar;
        b44 b44Var = this.S;
        o54 o54Var = b44Var.p3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                x44 x44Var = (x44) this.P.get(i2);
                if (x44Var.getSpan() == null || (qmVar = (qm) o54Var.e2.get(x44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (x44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(x44Var.getPaddingLeft() + x44Var.getLeft(), height, x44Var.getRight() - x44Var.getPaddingRight(), ((x44Var.getMeasuredHeight() + height) - x44Var.getPaddingBottom()) - x44Var.getPaddingTop());
                    float f5 = x44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (o54Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - o54Var.v2 < b44Var.G1() && o54Var.t2 >= 0 && o54Var.u2 >= 0 && o54Var.v2 > 0) {
                            int T = RecyclerView.T(x44Var);
                            int i3 = o54Var.t2;
                            int i4 = T - i3;
                            int i5 = o54Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - o54Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = f73.g.getInterpolation(m4f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = bm.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(bm.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    qmVar.setAlpha((int) (255.0f * f4));
                    qmVar.setBounds(rect);
                    qmVar.setColorFilter(o54Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        qmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        qmVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // eu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.p3.Q.invalidate();
                return;
            }
            ut5[] ut5VarArr = ((x44) arrayList.get(i)).f;
            if (ut5VarArr != null) {
                ut5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // eu3
    public final void i(long j) {
        qm qmVar;
        o54 o54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            x44 x44Var = (x44) this.P.get(i);
            bn span = x44Var.getSpan();
            ut5[] ut5VarArr = x44Var.f;
            if (span != null && (qmVar = (qm) o54Var.e2.get(x44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                ut5 Q = hmVar.Q(ut5VarArr[i2], i2);
                ut5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(rv7.d4);
                int height = (int) (x44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((x44Var.getPaddingLeft() + x44Var.getLeft()) - this.O, height, (x44Var.getRight() - x44Var.getPaddingRight()) - this.O, ((x44Var.getMeasuredHeight() + height) - x44Var.getPaddingTop()) - x44Var.getPaddingBottom());
                ut5VarArr[i2].d(rect);
                x44Var.b = qmVar;
                ut5VarArr[i2].z = qmVar.c() ? o54Var.f2 : null;
                arrayList.add(x44Var);
            }
        }
    }
}
