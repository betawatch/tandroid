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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class z5a extends ht3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = hc6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ a6a U;

    public z5a(a6a a6aVar) {
        this.U = a6aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // ht3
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
        a6a a6aVar = this.U;
        boolean z2 = true;
        boolean z3 = a6aVar.m3.a0 == 13 || this.R < 1.0f || a6aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                y6a y6aVar = this.U.m3;
                if (elapsedRealtime - y6aVar.R1 < y6aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        h6a h6aVar = (h6a) this.P.get(i4);
                        if (h6aVar.O != 0.0f || h6aVar.T != 0.0f || h6aVar.J != null || h6aVar.getTranslationX() != 0.0f || h6aVar.getTranslationY() != 0.0f || h6aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = h6aVar.c;
                            y6a y6aVar2 = this.U.m3;
                            if (i5 > y6aVar2.P1 && i5 < y6aVar2.Q1) {
                                break;
                            }
                        }
                        if (h6aVar.R) {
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
        float f2 = nm5.b ? 1.0f : f;
        if (!z2 && !nm5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // ht3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // ht3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            h6a h6aVar = (h6a) arrayList.get(i);
            if (!h6aVar.b) {
                if (h6aVar.a) {
                    h6aVar.F.setBounds(h6aVar.G);
                    h6aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = h6aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, h6aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // ht3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        y6a y6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                h6a h6aVar = (h6a) this.P.get(i3);
                if (!h6aVar.b) {
                    float scaleX = h6aVar.getScaleX();
                    int i4 = y6aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = h6aVar.O;
                    if (f3 != 0.0f || (h6aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : h6aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (y6aVar.R1 <= 0 || SystemClock.elapsedRealtime() - y6aVar.R1 >= y6aVar.e()) ? i2 : 1;
                    if (i5 == 0 || y6aVar.P1 < 0 || y6aVar.Q1 < 0 || y6aVar.R1 <= 0) {
                        f2 *= h6aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(h6aVar);
                        int i6 = y6aVar.P1;
                        int i7 = S - i6;
                        int i8 = y6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = yze.a((SystemClock.elapsedRealtime() - y6aVar.R1) / y6aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = pl.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(pl.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = pl.Q;
                    rect.set(h6aVar.getPaddingLeft() + ((int) h6aVar.getX()), h6aVar.getPaddingTop(), (h6aVar.getWidth() + ((int) h6aVar.getX())) - h6aVar.getPaddingRight(), h6aVar.getHeight() - h6aVar.getPaddingBottom());
                    if (!y6aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) h6aVar.getTranslationY());
                    }
                    if (h6aVar.a) {
                        drawable = y6aVar.getPremiumStar();
                        int i9 = y6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(es7.d4);
                    } else if (h6aVar.s || h6aVar.R) {
                        ImageReceiver imageReceiver = h6aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((h6aVar.e != null || y6aVar.a0 == 13) && !h6aVar.b && (drawable = h6aVar.F) != null) {
                        drawable.setAlpha(es7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = y6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = h6aVar.F;
                        if (drawable2 instanceof em) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    h6aVar.P = f7;
                    h6aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = h6aVar.T;
                        if (f8 > 1.0f && (i = y6aVar.a0) != 3 && i != 4 && i != 6) {
                            float T1 = pl.T1(1.0f, 0.85f, f8);
                            canvas.scale(T1, T1, rect.centerX(), rect.centerY());
                        }
                        int i10 = y6aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            h6aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, h6aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, h6aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // ht3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.m3.i0.invalidate();
                return;
            }
            gr5 gr5Var = ((h6a) arrayList.get(i)).f[this.L];
            if (gr5Var != null) {
                gr5Var.c();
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
    @Override // ht3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        gr5[] gr5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        y6a y6aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            h6a h6aVar = (h6a) this.P.get(i6);
            boolean z = h6aVar.b;
            gr5[] gr5VarArr2 = h6aVar.f;
            if (!z) {
                if (h6aVar.a) {
                    premiumStar = y6aVar.getPremiumStar();
                    int i7 = y6aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = h6aVar.O;
                    if (f3 != 0.0f || h6aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(h6aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(es7.d4);
                        int width = (h6aVar.getWidth() - h6aVar.getPaddingLeft()) - h6aVar.getPaddingRight();
                        int height = (h6aVar.getHeight() - h6aVar.getPaddingTop()) - h6aVar.getPaddingBottom();
                        Rect rect2 = pl.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((h6aVar.getWidth() / 2.0f) - ((h6aVar.getScaleX() * f4) * f2)), (int) ((h6aVar.getHeight() / 2.0f) - ((h6aVar.getScaleY() * f5) * f2)), (int) ((h6aVar.getScaleX() * f4 * f2) + (h6aVar.getWidth() / 2.0f)), (int) ((h6aVar.getScaleY() * f5 * f2) + (h6aVar.getHeight() / 2.0f)));
                        rect2.offset(h6aVar.getLeft() - this.O, i5);
                        Rect rect3 = h6aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            h6aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        h6aVar.setDrawable(premiumStar);
                        arrayList.add(h6aVar);
                    }
                } else {
                    if (y6aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - y6aVar.R1 >= y6aVar.e()) {
                        f = 4.0f;
                    } else if (y6aVar.P1 < 0 || y6aVar.Q1 < 0 || y6aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        gr5VarArr = gr5VarArr2;
                        alpha = h6aVar.getAlpha() * 1.0f;
                        if (!h6aVar.s || h6aVar.R) {
                            imageReceiver = h6aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (h6aVar.e != null) {
                                Drawable drawable = h6aVar.F;
                                em emVar = drawable instanceof em ? (em) drawable : null;
                                if (emVar != null && (imageReceiver = emVar.k) != null) {
                                    emVar.setAlpha((int) (alpha * 255.0f));
                                    h6aVar.setDrawable(emVar);
                                    h6aVar.F.setColorFilter(y6aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((y6aVar.M1 || (y6aVar.N1 && h6aVar.M)) ? false : true);
                        if (h6aVar.M) {
                            imageReceiver.q0(pl.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        gr5 Q = imageReceiver.Q(gr5VarArr[i8], i8);
                        gr5VarArr[i8] = Q;
                        Q.c = j;
                        h6aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            h6aVar.r.y().R(j);
                        }
                        if (h6aVar.r.m() != null) {
                            h6aVar.r.m().D(j);
                        }
                        h6aVar.getWidth();
                        h6aVar.getPaddingLeft();
                        h6aVar.getPaddingRight();
                        h6aVar.getHeight();
                        h6aVar.getPaddingTop();
                        h6aVar.getPaddingBottom();
                        rect = pl.Q;
                        rect.set(h6aVar.getPaddingLeft(), h6aVar.getPaddingTop(), h6aVar.getWidth() - h6aVar.getPaddingRight(), h6aVar.getHeight() - h6aVar.getPaddingBottom());
                        if (h6aVar.M && (i4 = y6aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((h6aVar.getLeft() + ((int) h6aVar.getTranslationX())) - this.O, 0);
                        gr5VarArr[i8].d(rect);
                        h6aVar.P = 1.0f;
                        i2 = i3;
                        h6aVar.Q = i2;
                        arrayList.add(h6aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(h6aVar);
                        int i9 = y6aVar.P1;
                        int i10 = S - i9;
                        int i11 = y6aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            gr5VarArr = gr5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            gr5VarArr = gr5VarArr2;
                            i3 = i6;
                            float a = yze.a((SystemClock.elapsedRealtime() - y6aVar.R1) / y6aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = pl.s(a, f6, f7, f8);
                            this.T.getInterpolation(pl.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (h6aVar.s) {
                        }
                        imageReceiver = h6aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((y6aVar.M1 || (y6aVar.N1 && h6aVar.M)) ? false : true);
                        if (h6aVar.M) {
                        }
                        int i82 = this.L;
                        gr5 Q2 = imageReceiver.Q(gr5VarArr[i82], i82);
                        gr5VarArr[i82] = Q2;
                        Q2.c = j;
                        h6aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (h6aVar.r.m() != null) {
                        }
                        h6aVar.getWidth();
                        h6aVar.getPaddingLeft();
                        h6aVar.getPaddingRight();
                        h6aVar.getHeight();
                        h6aVar.getPaddingTop();
                        h6aVar.getPaddingBottom();
                        rect = pl.Q;
                        rect.set(h6aVar.getPaddingLeft(), h6aVar.getPaddingTop(), h6aVar.getWidth() - h6aVar.getPaddingRight(), h6aVar.getHeight() - h6aVar.getPaddingBottom());
                        if (h6aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((h6aVar.getLeft() + ((int) h6aVar.getTranslationX())) - this.O, 0);
                        gr5VarArr[i82].d(rect);
                        h6aVar.P = 1.0f;
                        i2 = i3;
                        h6aVar.Q = i2;
                        arrayList.add(h6aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    gr5VarArr = gr5VarArr2;
                    alpha = h6aVar.getAlpha() * 1.0f;
                    if (h6aVar.s) {
                    }
                    imageReceiver = h6aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((y6aVar.M1 || (y6aVar.N1 && h6aVar.M)) ? false : true);
                    if (h6aVar.M) {
                    }
                    int i822 = this.L;
                    gr5 Q22 = imageReceiver.Q(gr5VarArr[i822], i822);
                    gr5VarArr[i822] = Q22;
                    Q22.c = j;
                    h6aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (h6aVar.r.m() != null) {
                    }
                    h6aVar.getWidth();
                    h6aVar.getPaddingLeft();
                    h6aVar.getPaddingRight();
                    h6aVar.getHeight();
                    h6aVar.getPaddingTop();
                    h6aVar.getPaddingBottom();
                    rect = pl.Q;
                    rect.set(h6aVar.getPaddingLeft(), h6aVar.getPaddingTop(), h6aVar.getWidth() - h6aVar.getPaddingRight(), h6aVar.getHeight() - h6aVar.getPaddingBottom());
                    if (h6aVar.M) {
                    }
                    i = 0;
                    rect.offset((h6aVar.getLeft() + ((int) h6aVar.getTranslationX())) - this.O, 0);
                    gr5VarArr[i822].d(rect);
                    h6aVar.P = 1.0f;
                    i2 = i3;
                    h6aVar.Q = i2;
                    arrayList.add(h6aVar);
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

    public final void m(Canvas canvas, Drawable drawable, h6a h6aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((h6aVar.s || h6aVar.R) && h6aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = h6aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), h6aVar.h.x());
            h6aVar.h.setAlpha(f);
            h6aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
