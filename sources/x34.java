// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x34 extends cu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ z34 S;

    public x34(z34 z34Var) {
        this.S = z34Var;
    }

    @Override // cu3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        z34 z34Var = this.S;
        m54 m54Var = z34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || doa.o() == 0 || !we6.e(16388);
        if (!z2) {
            boolean z3 = m54Var.v2 > 0 && SystemClock.elapsedRealtime() - m54Var.v2 < z34Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                v44 v44Var = (v44) this.P.get(i4);
                if (v44Var.h != 0.0f || v44Var.n != null || ((i3 = v44Var.a) > m54Var.t2 && i3 < m54Var.u2 && z3)) {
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

    @Override // cu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            v44 v44Var = (v44) arrayList.get(i);
            qm qmVar = v44Var.b;
            if (qmVar != null) {
                st5 st5Var = v44Var.f[this.L];
                hm hmVar = qmVar.k;
                if (hmVar != null) {
                    hmVar.setAlpha(qmVar.l);
                    qmVar.k.h(canvas, st5Var);
                }
            }
            i++;
        }
    }

    @Override // cu3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        qm qmVar;
        z34 z34Var = this.S;
        m54 m54Var = z34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                v44 v44Var = (v44) this.P.get(i2);
                if (v44Var.getSpan() == null || (qmVar = (qm) m54Var.e2.get(v44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (v44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(v44Var.getPaddingLeft() + v44Var.getLeft(), height, v44Var.getRight() - v44Var.getPaddingRight(), ((v44Var.getMeasuredHeight() + height) - v44Var.getPaddingBottom()) - v44Var.getPaddingTop());
                    float f5 = v44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (m54Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - m54Var.v2 < z34Var.G1() && m54Var.t2 >= 0 && m54Var.u2 >= 0 && m54Var.v2 > 0) {
                            int T = RecyclerView.T(v44Var);
                            int i3 = m54Var.t2;
                            int i4 = T - i3;
                            int i5 = m54Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - m54Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = f73.g.getInterpolation(c4f.a(elapsedRealtime, 0.0f, 1.0f));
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
                    qmVar.setColorFilter(m54Var.f2);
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

    @Override // cu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.p3.Q.invalidate();
                return;
            }
            st5[] st5VarArr = ((v44) arrayList.get(i)).f;
            if (st5VarArr != null) {
                st5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // cu3
    public final void i(long j) {
        qm qmVar;
        m54 m54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            v44 v44Var = (v44) this.P.get(i);
            bn span = v44Var.getSpan();
            st5[] st5VarArr = v44Var.f;
            if (span != null && (qmVar = (qm) m54Var.e2.get(v44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                st5 Q = hmVar.Q(st5VarArr[i2], i2);
                st5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(ov7.d4);
                int height = (int) (v44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((v44Var.getPaddingLeft() + v44Var.getLeft()) - this.O, height, (v44Var.getRight() - v44Var.getPaddingRight()) - this.O, ((v44Var.getMeasuredHeight() + height) - v44Var.getPaddingTop()) - v44Var.getPaddingBottom());
                st5VarArr[i2].d(rect);
                v44Var.b = qmVar;
                st5VarArr[i2].z = qmVar.c() ? m54Var.f2 : null;
                arrayList.add(v44Var);
            }
        }
    }
}
