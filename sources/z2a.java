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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z2a extends pr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = l96.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ a3a U;

    public z2a(a3a a3aVar) {
        this.U = a3aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // pr3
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
                this.R = (bwe.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        a3a a3aVar = this.U;
        boolean z2 = true;
        boolean z3 = a3aVar.m3.a0 == 13 || this.R < 1.0f || a3aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                y3a y3aVar = this.U.m3;
                if (elapsedRealtime - y3aVar.R1 < y3aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        h3a h3aVar = (h3a) this.P.get(i4);
                        if (h3aVar.O != 0.0f || h3aVar.T != 0.0f || h3aVar.J != null || h3aVar.getTranslationX() != 0.0f || h3aVar.getTranslationY() != 0.0f || h3aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = h3aVar.c;
                            y3a y3aVar2 = this.U.m3;
                            if (i5 > y3aVar2.P1 && i5 < y3aVar2.Q1) {
                                break;
                            }
                        }
                        if (h3aVar.R) {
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
        float f2 = qj5.b ? 1.0f : f;
        if (!z2 && !qj5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // pr3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // pr3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            h3a h3aVar = (h3a) arrayList.get(i);
            if (!h3aVar.b) {
                if (h3aVar.a) {
                    h3aVar.F.setBounds(h3aVar.G);
                    h3aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = h3aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, h3aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // pr3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        y3a y3aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                h3a h3aVar = (h3a) this.P.get(i3);
                if (!h3aVar.b) {
                    float scaleX = h3aVar.getScaleX();
                    int i4 = y3aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = h3aVar.O;
                    if (f3 != 0.0f || (h3aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : h3aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (y3aVar.R1 <= 0 || SystemClock.elapsedRealtime() - y3aVar.R1 >= y3aVar.e()) ? i2 : 1;
                    if (i5 == 0 || y3aVar.P1 < 0 || y3aVar.Q1 < 0 || y3aVar.R1 <= 0) {
                        f2 *= h3aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(h3aVar);
                        int i6 = y3aVar.P1;
                        int i7 = S - i6;
                        int i8 = y3aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = bwe.a((SystemClock.elapsedRealtime() - y3aVar.R1) / y3aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = gl.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(gl.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = gl.Q;
                    rect.set(h3aVar.getPaddingLeft() + ((int) h3aVar.getX()), h3aVar.getPaddingTop(), (h3aVar.getWidth() + ((int) h3aVar.getX())) - h3aVar.getPaddingRight(), h3aVar.getHeight() - h3aVar.getPaddingBottom());
                    if (!y3aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) h3aVar.getTranslationY());
                    }
                    if (h3aVar.a) {
                        drawable = y3aVar.getPremiumStar();
                        int i9 = y3aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(ep7.d4);
                    } else if (h3aVar.s || h3aVar.R) {
                        ImageReceiver imageReceiver = h3aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((h3aVar.e != null || y3aVar.a0 == 13) && !h3aVar.b && (drawable = h3aVar.F) != null) {
                        drawable.setAlpha(ep7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = y3aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = h3aVar.F;
                        if (drawable2 instanceof vl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    h3aVar.P = f7;
                    h3aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = h3aVar.T;
                        if (f8 > 1.0f && (i = y3aVar.a0) != 3 && i != 4 && i != 6) {
                            float S1 = gl.S1(1.0f, 0.85f, f8);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = y3aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            h3aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, h3aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, h3aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // pr3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.m3.i0.invalidate();
                return;
            }
            ko5 ko5Var = ((h3a) arrayList.get(i)).f[this.L];
            if (ko5Var != null) {
                ko5Var.c();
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
    @Override // pr3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        ko5[] ko5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        y3a y3aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            h3a h3aVar = (h3a) this.P.get(i6);
            boolean z = h3aVar.b;
            ko5[] ko5VarArr2 = h3aVar.f;
            if (!z) {
                if (h3aVar.a) {
                    premiumStar = y3aVar.getPremiumStar();
                    int i7 = y3aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = h3aVar.O;
                    if (f3 != 0.0f || h3aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(h3aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(ep7.d4);
                        int width = (h3aVar.getWidth() - h3aVar.getPaddingLeft()) - h3aVar.getPaddingRight();
                        int height = (h3aVar.getHeight() - h3aVar.getPaddingTop()) - h3aVar.getPaddingBottom();
                        Rect rect2 = gl.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((h3aVar.getWidth() / 2.0f) - ((h3aVar.getScaleX() * f4) * f2)), (int) ((h3aVar.getHeight() / 2.0f) - ((h3aVar.getScaleY() * f5) * f2)), (int) ((h3aVar.getScaleX() * f4 * f2) + (h3aVar.getWidth() / 2.0f)), (int) ((h3aVar.getScaleY() * f5 * f2) + (h3aVar.getHeight() / 2.0f)));
                        rect2.offset(h3aVar.getLeft() - this.O, i5);
                        Rect rect3 = h3aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            h3aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        h3aVar.setDrawable(premiumStar);
                        arrayList.add(h3aVar);
                    }
                } else {
                    if (y3aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - y3aVar.R1 >= y3aVar.e()) {
                        f = 4.0f;
                    } else if (y3aVar.P1 < 0 || y3aVar.Q1 < 0 || y3aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        ko5VarArr = ko5VarArr2;
                        alpha = h3aVar.getAlpha() * 1.0f;
                        if (!h3aVar.s || h3aVar.R) {
                            imageReceiver = h3aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (h3aVar.e != null) {
                                Drawable drawable = h3aVar.F;
                                vl vlVar = drawable instanceof vl ? (vl) drawable : null;
                                if (vlVar != null && (imageReceiver = vlVar.k) != null) {
                                    vlVar.setAlpha((int) (alpha * 255.0f));
                                    h3aVar.setDrawable(vlVar);
                                    h3aVar.F.setColorFilter(y3aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((y3aVar.M1 || (y3aVar.N1 && h3aVar.M)) ? false : true);
                        if (h3aVar.M) {
                            imageReceiver.q0(gl.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        ko5 Q = imageReceiver.Q(ko5VarArr[i8], i8);
                        ko5VarArr[i8] = Q;
                        Q.c = j;
                        h3aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            h3aVar.r.y().Q(j);
                        }
                        if (h3aVar.r.m() != null) {
                            h3aVar.r.m().D(j);
                        }
                        h3aVar.getWidth();
                        h3aVar.getPaddingLeft();
                        h3aVar.getPaddingRight();
                        h3aVar.getHeight();
                        h3aVar.getPaddingTop();
                        h3aVar.getPaddingBottom();
                        rect = gl.Q;
                        rect.set(h3aVar.getPaddingLeft(), h3aVar.getPaddingTop(), h3aVar.getWidth() - h3aVar.getPaddingRight(), h3aVar.getHeight() - h3aVar.getPaddingBottom());
                        if (h3aVar.M && (i4 = y3aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((h3aVar.getLeft() + ((int) h3aVar.getTranslationX())) - this.O, 0);
                        ko5VarArr[i8].d(rect);
                        h3aVar.P = 1.0f;
                        i2 = i3;
                        h3aVar.Q = i2;
                        arrayList.add(h3aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(h3aVar);
                        int i9 = y3aVar.P1;
                        int i10 = S - i9;
                        int i11 = y3aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            ko5VarArr = ko5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            ko5VarArr = ko5VarArr2;
                            i3 = i6;
                            float a = bwe.a((SystemClock.elapsedRealtime() - y3aVar.R1) / y3aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = gl.s(a, f6, f7, f8);
                            this.T.getInterpolation(gl.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (h3aVar.s) {
                        }
                        imageReceiver = h3aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((y3aVar.M1 || (y3aVar.N1 && h3aVar.M)) ? false : true);
                        if (h3aVar.M) {
                        }
                        int i82 = this.L;
                        ko5 Q2 = imageReceiver.Q(ko5VarArr[i82], i82);
                        ko5VarArr[i82] = Q2;
                        Q2.c = j;
                        h3aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (h3aVar.r.m() != null) {
                        }
                        h3aVar.getWidth();
                        h3aVar.getPaddingLeft();
                        h3aVar.getPaddingRight();
                        h3aVar.getHeight();
                        h3aVar.getPaddingTop();
                        h3aVar.getPaddingBottom();
                        rect = gl.Q;
                        rect.set(h3aVar.getPaddingLeft(), h3aVar.getPaddingTop(), h3aVar.getWidth() - h3aVar.getPaddingRight(), h3aVar.getHeight() - h3aVar.getPaddingBottom());
                        if (h3aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((h3aVar.getLeft() + ((int) h3aVar.getTranslationX())) - this.O, 0);
                        ko5VarArr[i82].d(rect);
                        h3aVar.P = 1.0f;
                        i2 = i3;
                        h3aVar.Q = i2;
                        arrayList.add(h3aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    ko5VarArr = ko5VarArr2;
                    alpha = h3aVar.getAlpha() * 1.0f;
                    if (h3aVar.s) {
                    }
                    imageReceiver = h3aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((y3aVar.M1 || (y3aVar.N1 && h3aVar.M)) ? false : true);
                    if (h3aVar.M) {
                    }
                    int i822 = this.L;
                    ko5 Q22 = imageReceiver.Q(ko5VarArr[i822], i822);
                    ko5VarArr[i822] = Q22;
                    Q22.c = j;
                    h3aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (h3aVar.r.m() != null) {
                    }
                    h3aVar.getWidth();
                    h3aVar.getPaddingLeft();
                    h3aVar.getPaddingRight();
                    h3aVar.getHeight();
                    h3aVar.getPaddingTop();
                    h3aVar.getPaddingBottom();
                    rect = gl.Q;
                    rect.set(h3aVar.getPaddingLeft(), h3aVar.getPaddingTop(), h3aVar.getWidth() - h3aVar.getPaddingRight(), h3aVar.getHeight() - h3aVar.getPaddingBottom());
                    if (h3aVar.M) {
                    }
                    i = 0;
                    rect.offset((h3aVar.getLeft() + ((int) h3aVar.getTranslationX())) - this.O, 0);
                    ko5VarArr[i822].d(rect);
                    h3aVar.P = 1.0f;
                    i2 = i3;
                    h3aVar.Q = i2;
                    arrayList.add(h3aVar);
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

    public final void m(Canvas canvas, Drawable drawable, h3a h3aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((h3aVar.s || h3aVar.R) && h3aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = h3aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), h3aVar.h.x());
            h3aVar.h.setAlpha(f);
            h3aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
