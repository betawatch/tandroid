// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y5a extends gt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = fc6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ z5a U;

    public y5a(z5a z5aVar) {
        this.U = z5aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // gt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        int i3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        this.R = 1.0f;
        if (!arrayList.isEmpty()) {
            View view = (View) this.P.get(0);
            if (view.getY() > (this.U.getHeight() - this.U.getPaddingBottom()) - view.getHeight()) {
                this.R = (yze.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        z5a z5aVar = this.U;
        boolean z2 = true;
        boolean z3 = z5aVar.m3.a0 == 13 || this.R < 1.0f || z5aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                x6a x6aVar = this.U.m3;
                if (elapsedRealtime - x6aVar.R1 < x6aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        g6a g6aVar = (g6a) this.P.get(i4);
                        if (g6aVar.O != 0.0f || g6aVar.T != 0.0f || g6aVar.J != null || g6aVar.getTranslationX() != 0.0f || g6aVar.getTranslationY() != 0.0f || g6aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = g6aVar.c;
                            x6a x6aVar2 = this.U.m3;
                            if (i5 > x6aVar2.P1 && i5 < x6aVar2.Q1) {
                                break;
                            }
                        }
                        if (g6aVar.R) {
                            break;
                        }
                    }
                }
            }
            z = false;
            while (i4 < this.P.size()) {
            }
        }
        z2 = z3;
        float f2 = lm5.b ? 1.0f : f;
        if (!z2 && !lm5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // gt3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // gt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            g6a g6aVar = (g6a) arrayList.get(i);
            if (!g6aVar.b) {
                if (g6aVar.a) {
                    g6aVar.F.setBounds(g6aVar.G);
                    g6aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = g6aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, g6aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // gt3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        x6a x6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                g6a g6aVar = (g6a) this.P.get(i3);
                if (!g6aVar.b) {
                    float scaleX = g6aVar.getScaleX();
                    int i4 = x6aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = g6aVar.O;
                    if (f3 != 0.0f || (g6aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : g6aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (x6aVar.R1 <= 0 || SystemClock.elapsedRealtime() - x6aVar.R1 >= x6aVar.e()) ? i2 : 1;
                    if (i5 == 0 || x6aVar.P1 < 0 || x6aVar.Q1 < 0 || x6aVar.R1 <= 0) {
                        f2 *= g6aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(g6aVar);
                        int i6 = x6aVar.P1;
                        int i7 = S - i6;
                        int i8 = x6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = yze.a((SystemClock.elapsedRealtime() - x6aVar.R1) / x6aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = ol.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(ol.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = ol.Q;
                    rect.set(g6aVar.getPaddingLeft() + ((int) g6aVar.getX()), g6aVar.getPaddingTop(), (g6aVar.getWidth() + ((int) g6aVar.getX())) - g6aVar.getPaddingRight(), g6aVar.getHeight() - g6aVar.getPaddingBottom());
                    if (!x6aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) g6aVar.getTranslationY());
                    }
                    if (g6aVar.a) {
                        drawable = x6aVar.getPremiumStar();
                        int i9 = x6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(ds7.d4);
                    } else if (g6aVar.s || g6aVar.R) {
                        ImageReceiver imageReceiver = g6aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((g6aVar.e != null || x6aVar.a0 == 13) && !g6aVar.b && (drawable = g6aVar.F) != null) {
                        drawable.setAlpha(ds7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = x6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = g6aVar.F;
                        if (drawable2 instanceof dm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    g6aVar.P = f7;
                    g6aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = g6aVar.T;
                        if (f8 > 1.0f && (i = x6aVar.a0) != 3 && i != 4 && i != 6) {
                            float S1 = ol.S1(1.0f, 0.85f, f8);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = x6aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            g6aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, g6aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, g6aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // gt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.m3.i0.invalidate();
                return;
            }
            er5 er5Var = ((g6a) arrayList.get(i)).f[this.L];
            if (er5Var != null) {
                er5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c9  */
    @Override // gt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        er5[] er5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        x6a x6aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            g6a g6aVar = (g6a) this.P.get(i6);
            boolean z = g6aVar.b;
            er5[] er5VarArr2 = g6aVar.f;
            if (!z) {
                if (g6aVar.a) {
                    premiumStar = x6aVar.getPremiumStar();
                    int i7 = x6aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = g6aVar.O;
                    if (f3 != 0.0f || g6aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(g6aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(ds7.d4);
                        int width = (g6aVar.getWidth() - g6aVar.getPaddingLeft()) - g6aVar.getPaddingRight();
                        int height = (g6aVar.getHeight() - g6aVar.getPaddingTop()) - g6aVar.getPaddingBottom();
                        Rect rect2 = ol.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((g6aVar.getWidth() / 2.0f) - ((g6aVar.getScaleX() * f4) * f2)), (int) ((g6aVar.getHeight() / 2.0f) - ((g6aVar.getScaleY() * f5) * f2)), (int) ((g6aVar.getScaleX() * f4 * f2) + (g6aVar.getWidth() / 2.0f)), (int) ((g6aVar.getScaleY() * f5 * f2) + (g6aVar.getHeight() / 2.0f)));
                        rect2.offset(g6aVar.getLeft() - this.O, i5);
                        Rect rect3 = g6aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            g6aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        g6aVar.setDrawable(premiumStar);
                        arrayList.add(g6aVar);
                    }
                } else {
                    if (x6aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - x6aVar.R1 >= x6aVar.e()) {
                        f = 4.0f;
                    } else if (x6aVar.P1 < 0 || x6aVar.Q1 < 0 || x6aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        er5VarArr = er5VarArr2;
                        alpha = g6aVar.getAlpha() * 1.0f;
                        if (!g6aVar.s || g6aVar.R) {
                            imageReceiver = g6aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (g6aVar.e != null) {
                                Drawable drawable = g6aVar.F;
                                dm dmVar = drawable instanceof dm ? (dm) drawable : null;
                                if (dmVar != null && (imageReceiver = dmVar.k) != null) {
                                    dmVar.setAlpha((int) (alpha * 255.0f));
                                    g6aVar.setDrawable(dmVar);
                                    g6aVar.F.setColorFilter(x6aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((x6aVar.M1 || (x6aVar.N1 && g6aVar.M)) ? false : true);
                        if (g6aVar.M) {
                            imageReceiver.q0(ol.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        er5 Q = imageReceiver.Q(er5VarArr[i8], i8);
                        er5VarArr[i8] = Q;
                        Q.c = j;
                        g6aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            g6aVar.r.y().R(j);
                        }
                        if (g6aVar.r.m() != null) {
                            g6aVar.r.m().D(j);
                        }
                        g6aVar.getWidth();
                        g6aVar.getPaddingLeft();
                        g6aVar.getPaddingRight();
                        g6aVar.getHeight();
                        g6aVar.getPaddingTop();
                        g6aVar.getPaddingBottom();
                        rect = ol.Q;
                        rect.set(g6aVar.getPaddingLeft(), g6aVar.getPaddingTop(), g6aVar.getWidth() - g6aVar.getPaddingRight(), g6aVar.getHeight() - g6aVar.getPaddingBottom());
                        if (g6aVar.M && (i4 = x6aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((g6aVar.getLeft() + ((int) g6aVar.getTranslationX())) - this.O, 0);
                        er5VarArr[i8].d(rect);
                        g6aVar.P = 1.0f;
                        i2 = i3;
                        g6aVar.Q = i2;
                        arrayList.add(g6aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(g6aVar);
                        int i9 = x6aVar.P1;
                        int i10 = S - i9;
                        int i11 = x6aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            er5VarArr = er5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            er5VarArr = er5VarArr2;
                            i3 = i6;
                            float a = yze.a((SystemClock.elapsedRealtime() - x6aVar.R1) / x6aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = ol.s(a, f6, f7, f8);
                            this.T.getInterpolation(ol.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (g6aVar.s) {
                        }
                        imageReceiver = g6aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((x6aVar.M1 || (x6aVar.N1 && g6aVar.M)) ? false : true);
                        if (g6aVar.M) {
                        }
                        int i82 = this.L;
                        er5 Q2 = imageReceiver.Q(er5VarArr[i82], i82);
                        er5VarArr[i82] = Q2;
                        Q2.c = j;
                        g6aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (g6aVar.r.m() != null) {
                        }
                        g6aVar.getWidth();
                        g6aVar.getPaddingLeft();
                        g6aVar.getPaddingRight();
                        g6aVar.getHeight();
                        g6aVar.getPaddingTop();
                        g6aVar.getPaddingBottom();
                        rect = ol.Q;
                        rect.set(g6aVar.getPaddingLeft(), g6aVar.getPaddingTop(), g6aVar.getWidth() - g6aVar.getPaddingRight(), g6aVar.getHeight() - g6aVar.getPaddingBottom());
                        if (g6aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((g6aVar.getLeft() + ((int) g6aVar.getTranslationX())) - this.O, 0);
                        er5VarArr[i82].d(rect);
                        g6aVar.P = 1.0f;
                        i2 = i3;
                        g6aVar.Q = i2;
                        arrayList.add(g6aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    er5VarArr = er5VarArr2;
                    alpha = g6aVar.getAlpha() * 1.0f;
                    if (g6aVar.s) {
                    }
                    imageReceiver = g6aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((x6aVar.M1 || (x6aVar.N1 && g6aVar.M)) ? false : true);
                    if (g6aVar.M) {
                    }
                    int i822 = this.L;
                    er5 Q22 = imageReceiver.Q(er5VarArr[i822], i822);
                    er5VarArr[i822] = Q22;
                    Q22.c = j;
                    g6aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (g6aVar.r.m() != null) {
                    }
                    g6aVar.getWidth();
                    g6aVar.getPaddingLeft();
                    g6aVar.getPaddingRight();
                    g6aVar.getHeight();
                    g6aVar.getPaddingTop();
                    g6aVar.getPaddingBottom();
                    rect = ol.Q;
                    rect.set(g6aVar.getPaddingLeft(), g6aVar.getPaddingTop(), g6aVar.getWidth() - g6aVar.getPaddingRight(), g6aVar.getHeight() - g6aVar.getPaddingBottom());
                    if (g6aVar.M) {
                    }
                    i = 0;
                    rect.offset((g6aVar.getLeft() + ((int) g6aVar.getTranslationX())) - this.O, 0);
                    er5VarArr[i822].d(rect);
                    g6aVar.P = 1.0f;
                    i2 = i3;
                    g6aVar.Q = i2;
                    arrayList.add(g6aVar);
                    i6 = i2 + 1;
                    i5 = i;
                }
            }
            i = i5;
            i2 = i6;
            i6 = i2 + 1;
            i5 = i;
        }
    }

    public final void m(Canvas canvas, Drawable drawable, g6a g6aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((g6aVar.s || g6aVar.R) && g6aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = g6aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), g6aVar.h.x());
            g6aVar.h.setAlpha(f);
            g6aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
