// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class y8a extends kf9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final x8a k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ v9a n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8a(v9a v9aVar, Context context) {
        super(context, null);
        this.n3 = v9aVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new x8a(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(nm.M(4.0f));
        cke.l(this, 20, aje.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((cn) r1).c() != false) goto L10;
     */
    @Override // kf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof f9a) {
            f9a f9aVar = (f9a) view;
            if (!f9aVar.a) {
                Drawable drawable = f9aVar.H;
                if (drawable instanceof cn) {
                }
            }
            setSelectorDrawableColor(ro2.p(this.n3.j1, 30));
            return true;
        }
        cke.l(this, 20, aje.c6, this.r2);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0506 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x061e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:373:? A[RETURN, SYNTHETIC] */
    @Override // kf9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        boolean z;
        int i;
        int i2;
        Runnable runnable;
        float f;
        float f2;
        boolean z2;
        Rect rect;
        Drawable drawable;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        int i3;
        int i4;
        int i5;
        float alpha;
        ImageReceiver imageReceiver;
        Drawable premiumStar;
        int i6;
        float f4;
        float f5;
        float f6;
        Paint paint;
        ImageReceiver imageReceiver2;
        if (getVisibility() != 0) {
            return;
        }
        int i7 = 0;
        this.l3 = false;
        int saveCount = canvas.getSaveCount();
        int i8 = this.n3.d0;
        int i9 = 14;
        if (i8 != 6 && i8 != 14 && i8 != 13 && !this.I1.isEmpty()) {
            this.F1.setBounds(this.I1);
            canvas.save();
            ov2 ov2Var = this.q2;
            if (ov2Var != null) {
                ov2Var.accept(canvas);
            }
            this.F1.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        while (true) {
            int size = this.i3.size();
            sparseArray = this.i3;
            if (i10 >= size) {
                break;
            }
            ArrayList arrayList = (ArrayList) sparseArray.valueAt(i10);
            arrayList.clear();
            this.j3.add(arrayList);
            i10++;
        }
        sparseArray.clear();
        long j = 0;
        if (this.n3.U1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            v9a v9aVar = this.n3;
            if (elapsedRealtime - v9aVar.U1 < v9aVar.e()) {
                v9a v9aVar2 = this.n3;
                if (v9aVar2.R1 != null && v9aVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof f9a) {
                                f9a f9aVar = (f9a) childAt;
                                if (f9aVar.isPressed()) {
                                    float f9 = f9aVar.P;
                                    if (f9 != f8 && f9aVar.a0.d0 != i9) {
                                        f9aVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        f9aVar.invalidate();
                                    }
                                }
                                int i12 = f9aVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(f9aVar.getX(), f9aVar.getY());
                                if (f9aVar.w != null) {
                                    d8b collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, f9aVar.getWidth(), f9aVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, f9aVar.getWidth() / 2.0f, f9aVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, f9aVar.getWidth() / 2.0f, f9aVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, f9aVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                v9a v9aVar3 = f9aVar.a0;
                                boolean z4 = f9aVar.N;
                                if ((z4 || f9aVar.O || f9aVar.U > f6) && !f9aVar.b) {
                                    if (z4 || f9aVar.O) {
                                        float f11 = f9aVar.T;
                                        if (f11 < f8) {
                                            f9aVar.T = ((1000.0f / nm.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!f9aVar.N && !f9aVar.O) {
                                        float f12 = f9aVar.T;
                                        if (f12 > f6) {
                                            f9aVar.T = f12 - ((1000.0f / nm.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    f9aVar.U = Utilities.i(f9aVar.N ? h63.h.getInterpolation(f9aVar.T) : f8 - h63.h.getInterpolation(f8 - f9aVar.T), f8, f6);
                                    int M = nm.M(v9aVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = nm.M(v9aVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = nm.P;
                                    rectF.set(0.0f, 0.0f, f9aVar.getMeasuredWidth(), f9aVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!f9aVar.a) {
                                        Drawable drawable2 = f9aVar.H;
                                        if (!(drawable2 instanceof cn) || !((cn) drawable2).c()) {
                                            paint = v9aVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (f9aVar.getAlpha() * alpha2 * f9aVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = v9aVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (f9aVar.getAlpha() * alpha22 * f9aVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (f9aVar.getBackground() != null) {
                                    f9aVar.getBackground().setBounds((int) f9aVar.getX(), (int) f9aVar.getY(), f9aVar.getWidth() + ((int) f9aVar.getX()), f9aVar.getHeight() + ((int) f9aVar.getY()));
                                    f9aVar.getBackground().setAlpha((int) (f9aVar.getAlpha() * 255.0f));
                                    f9aVar.getBackground().draw(canvas);
                                    f9aVar.getBackground().setAlpha(yv7.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) rh4.n(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(f9aVar);
                                e9a e9aVar = f9aVar.L;
                                if (e9aVar != null && e9aVar.getVisibility() == 0 && f9aVar.L.getImageReceiver() == null && (imageReceiver2 = f9aVar.n) != null) {
                                    f9aVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = h63.g.getInterpolation(trh.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
                                if (interpolation < 1.0f) {
                                    float f15 = 1.0f - interpolation;
                                    i6 = i11;
                                    f5 = 0.0f;
                                    canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (f15 * 255.0f), 31);
                                    canvas.translate(childAt.getLeft(), childAt.getTop() + 0.0f);
                                    float f16 = (f15 * 0.5f) + 0.5f;
                                    canvas.scale(f16, f16, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                                    this.n3.R1.draw(canvas);
                                    canvas.restore();
                                } else {
                                    i6 = i11;
                                    f5 = 0.0f;
                                }
                            } else {
                                i6 = i11;
                                f4 = 1.0f;
                                f5 = 0.0f;
                            }
                            i11 = i6 + 1;
                            z3 = z5;
                            f8 = f4;
                            f7 = f5;
                            j = j2;
                            i7 = 0;
                            i9 = 14;
                        }
                    }
                    float f17 = f8;
                    long j3 = j;
                    int i13 = yv7.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        f9a f9aVar2 = (f9a) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(f9aVar2.getLeft(), f9aVar2.getY());
                        this.k3.a = f9aVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (f9aVar2.getLeft() << 1);
                        int measuredHeight = f9aVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            x8a x8aVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = x8aVar.b;
                            if (arrayList4 != null) {
                                x8aVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) x8aVar.b.get(0);
                                    if (view.getY() > (x8aVar.e.getHeight() - x8aVar.e.getPaddingBottom()) - view.getHeight()) {
                                        x8aVar.c = (trh.a((-((view.getY() - x8aVar.e.getHeight()) + x8aVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (ep5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                y8a y8aVar = x8aVar.e;
                                int i14 = 0;
                                while (i14 < x8aVar.b.size()) {
                                    f9a f9aVar3 = (f9a) x8aVar.b.get(i14);
                                    if (!f9aVar3.b) {
                                        boolean z6 = f9aVar3.a;
                                        v9a v9aVar4 = y8aVar.n3;
                                        if (z6) {
                                            premiumStar = v9aVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                f9aVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (v9aVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                v9a v9aVar5 = y8aVar.n3;
                                                if (elapsedRealtime2 - v9aVar5.U1 < v9aVar5.e()) {
                                                    v9a v9aVar6 = y8aVar.n3;
                                                    if (v9aVar6.S1 >= 0 && v9aVar6.T1 >= 0 && v9aVar6.U1 > j3) {
                                                        int U = RecyclerView.U(f9aVar3);
                                                        v9a v9aVar7 = y8aVar.n3;
                                                        int i15 = v9aVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = v9aVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = nm.s(trh.a((SystemClock.elapsedRealtime() - y8aVar.n3.U1) / v9aVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!f9aVar3.r || f9aVar3.S) {
                                                            imageReceiver = f9aVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (f9aVar3.e != null) {
                                                                Drawable drawable3 = f9aVar3.H;
                                                                cn cnVar = drawable3 instanceof cn ? (cn) drawable3 : null;
                                                                if (cnVar != null && (imageReceiver = cnVar.k) != null) {
                                                                    cnVar.setAlpha((int) (alpha * 255.0f));
                                                                    f9aVar3.setDrawable(cnVar);
                                                                    f9aVar3.H.setColorFilter(y8aVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = yv7.d4;
                                                        }
                                                        v9a v9aVar8 = y8aVar.n3;
                                                        imageReceiver.Q((v9aVar8.P1 || (v9aVar8.Q1 && f9aVar3.N)) ? false : true);
                                                        if (f9aVar3.N) {
                                                            imageReceiver.o0(0);
                                                        } else {
                                                            imageReceiver.o0(nm.M(4.0f));
                                                        }
                                                        f9aVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            f9aVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (f9aVar3.n.l() == null) {
                                                            f9aVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = yv7.d4;
                                                    }
                                                }
                                            }
                                            alpha = f9aVar3.getAlpha() * 1.0f;
                                            if (f9aVar3.r) {
                                            }
                                            imageReceiver = f9aVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            v9a v9aVar82 = y8aVar.n3;
                                            imageReceiver.Q((v9aVar82.P1 || (v9aVar82.Q1 && f9aVar3.N)) ? false : true);
                                            if (f9aVar3.N) {
                                            }
                                            f9aVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (f9aVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = yv7.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = yv7.d4;
                                }
                                y8a y8aVar2 = x8aVar.e;
                                if (x8aVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-x8aVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < x8aVar.b.size(); i18++) {
                                        f9a f9aVar4 = (f9a) x8aVar.b.get(i18);
                                        if (!f9aVar4.b) {
                                            float scaleX = f9aVar4.getScaleX();
                                            int i19 = y8aVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = f9aVar4.P;
                                            if (f21 != 0.0f || (f9aVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * f9aVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (y8aVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                v9a v9aVar9 = y8aVar2.n3;
                                                if (elapsedRealtime3 - v9aVar9.U1 < v9aVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        v9a v9aVar10 = y8aVar2.n3;
                                                        if (v9aVar10.S1 >= 0 && v9aVar10.T1 >= 0 && v9aVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(f9aVar4);
                                                            v9a v9aVar11 = y8aVar2.n3;
                                                            int i20 = v9aVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = v9aVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = trh.a((SystemClock.elapsedRealtime() - y8aVar2.n3.U1) / v9aVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = nm.s(a, f22, f23, f24);
                                                                scaleX *= (x8aVar.d.getInterpolation(nm.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = nm.Q;
                                                            rect.set(f9aVar4.getPaddingLeft() + ((int) f9aVar4.getX()), f9aVar4.getPaddingTop(), (f9aVar4.getWidth() + ((int) f9aVar4.getX())) - f9aVar4.getPaddingRight(), f9aVar4.getHeight() - f9aVar4.getPaddingBottom());
                                                            if (!y8aVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) f9aVar4.getTranslationY());
                                                            }
                                                            if (f9aVar4.a) {
                                                                drawable = y8aVar2.n3.getPremiumStar();
                                                                int i23 = y8aVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(yv7.d4);
                                                            } else if (f9aVar4.r || f9aVar4.S) {
                                                                ImageReceiver imageReceiver3 = f9aVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.h0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((f9aVar4.e != null || y8aVar2.n3.d0 == 13) && !f9aVar4.b && (drawable = f9aVar4.H) != null) {
                                                                drawable.setAlpha(yv7.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = y8aVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = f9aVar4.H;
                                                                if (drawable4 instanceof cn) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = x8aVar.c;
                                                            f9aVar4.Q = f25;
                                                            f9aVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = f9aVar4.U;
                                                                if (f3 > 1.0f && (i4 = y8aVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = nm.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = y8aVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    f9aVar4.getHeight();
                                                                    float f26 = x8aVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - x8aVar.c) * (1.0f - ((i18 * 2.0f) / x8aVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                x8aVar.a(canvas, drawable, f9aVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                x8aVar.a(canvas, drawable, f9aVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= f9aVar4.getAlpha();
                                                    rect = nm.Q;
                                                    rect.set(f9aVar4.getPaddingLeft() + ((int) f9aVar4.getX()), f9aVar4.getPaddingTop(), (f9aVar4.getWidth() + ((int) f9aVar4.getX())) - f9aVar4.getPaddingRight(), f9aVar4.getHeight() - f9aVar4.getPaddingBottom());
                                                    if (!y8aVar2.n3.B1) {
                                                        rect.offset(0, (int) f9aVar4.getTranslationY());
                                                    }
                                                    if (f9aVar4.a) {
                                                    }
                                                    porterDuffColorFilter = y8aVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = x8aVar.c;
                                                    f9aVar4.Q = f252;
                                                    f9aVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = f9aVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = nm.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = y8aVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    x8aVar.a(canvas, drawable, f9aVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= f9aVar4.getAlpha();
                                            rect = nm.Q;
                                            rect.set(f9aVar4.getPaddingLeft() + ((int) f9aVar4.getX()), f9aVar4.getPaddingTop(), (f9aVar4.getWidth() + ((int) f9aVar4.getX())) - f9aVar4.getPaddingRight(), f9aVar4.getHeight() - f9aVar4.getPaddingBottom());
                                            if (!y8aVar2.n3.B1) {
                                            }
                                            if (f9aVar4.a) {
                                            }
                                            porterDuffColorFilter = y8aVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = x8aVar.c;
                                            f9aVar4.Q = f2522;
                                            f9aVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = f9aVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = y8aVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            x8aVar.a(canvas, drawable, f9aVar4, f20);
                                            canvas.restore();
                                        }
                                    }
                                    f2 = 0.0f;
                                    f = 1.0f;
                                    canvas.restore();
                                } else {
                                    f2 = 0.0f;
                                    f = 1.0f;
                                }
                                canvas.restore();
                                i++;
                                f18 = f2;
                                f17 = f;
                                i13 = yv7.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = yv7.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof f9a) {
                            f9a f9aVar5 = (f9a) childAt2;
                            e9a e9aVar2 = f9aVar5.L;
                            if (e9aVar2 != null && e9aVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((f9aVar5.getX() + f9aVar5.getMeasuredWidth()) - f9aVar5.L.getMeasuredWidth()), (int) ((f9aVar5.getY() + f9aVar5.getMeasuredHeight()) - f9aVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = f9aVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof cn ? ((cn) drawable5).k : f9aVar5.f;
                                e9a e9aVar3 = f9aVar5.L;
                                if (!e9aVar3.h) {
                                    e9aVar3.setImageReceiver(imageReceiver4);
                                }
                                f9aVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (f9aVar5.M != null) {
                                canvas.save();
                                int M3 = nm.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((f9aVar5.getX() + f9aVar5.getMeasuredWidth()) - f27), (int) ((f9aVar5.getY() + f9aVar5.getMeasuredHeight()) - f27));
                                f9aVar5.M.setBounds(0, 0, M3, M3);
                                f9aVar5.M.draw(canvas);
                                canvas.restore();
                            }
                        } else if (childAt2 != null && childAt2 != this.n3.R1) {
                            canvas.save();
                            canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                    canvas.restoreToCount(saveCount);
                    runnable = ep5.c;
                    if (runnable == null) {
                        runnable.run();
                        ep5.c = null;
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        float f72 = 0.0f;
        float f82 = 1.0f;
        if (this.m3 != null) {
        }
        float f172 = f82;
        long j32 = j;
        int i132 = yv7.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = ep5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ep5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // kf9
    public final void n1() {
        if (ep5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v9a v9aVar = this.n3;
        if (this == v9aVar.l0) {
            v9aVar.Z0.H();
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v9a v9aVar = this.n3;
        if (this == v9aVar.l0) {
            v9aVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
