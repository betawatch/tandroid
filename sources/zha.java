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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class zha extends un9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final yha k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ xia n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zha(xia xiaVar, Context context) {
        super(context, null);
        this.n3 = xiaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new yha(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(cn.M(4.0f));
        f8c.l(this, 20, d7c.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((rn) r1).c() != false) goto L10;
     */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof gia) {
            gia giaVar = (gia) view;
            if (!giaVar.a) {
                Drawable drawable = giaVar.H;
                if (drawable instanceof rn) {
                }
            }
            setSelectorDrawableColor(mr2.p(this.n3.j1, 30));
            return true;
        }
        f8c.l(this, 20, d7c.c6, this.r2);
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
    @Override // un9, android.view.ViewGroup, android.view.View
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
            my2 my2Var = this.q2;
            if (my2Var != null) {
                my2Var.accept(canvas);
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
            xia xiaVar = this.n3;
            if (elapsedRealtime - xiaVar.U1 < xiaVar.e()) {
                xia xiaVar2 = this.n3;
                if (xiaVar2.R1 != null && xiaVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof gia) {
                                gia giaVar = (gia) childAt;
                                if (giaVar.isPressed()) {
                                    float f9 = giaVar.P;
                                    if (f9 != f8 && giaVar.a0.d0 != i9) {
                                        giaVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        giaVar.invalidate();
                                    }
                                }
                                int i12 = giaVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(giaVar.getX(), giaVar.getY());
                                if (giaVar.w != null) {
                                    pib collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, giaVar.getWidth(), giaVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, giaVar.getWidth() / 2.0f, giaVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, giaVar.getWidth() / 2.0f, giaVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, giaVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                xia xiaVar3 = giaVar.a0;
                                boolean z4 = giaVar.N;
                                if ((z4 || giaVar.O || giaVar.U > f6) && !giaVar.b) {
                                    if (z4 || giaVar.O) {
                                        float f11 = giaVar.T;
                                        if (f11 < f8) {
                                            giaVar.T = ((1000.0f / cn.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!giaVar.N && !giaVar.O) {
                                        float f12 = giaVar.T;
                                        if (f12 > f6) {
                                            giaVar.T = f12 - ((1000.0f / cn.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    giaVar.U = Utilities.i(giaVar.N ? k93.h.getInterpolation(giaVar.T) : f8 - k93.h.getInterpolation(f8 - giaVar.T), f8, f6);
                                    int M = cn.M(xiaVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = cn.M(xiaVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = cn.P;
                                    rectF.set(0.0f, 0.0f, giaVar.getMeasuredWidth(), giaVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!giaVar.a) {
                                        Drawable drawable2 = giaVar.H;
                                        if (!(drawable2 instanceof rn) || !((rn) drawable2).c()) {
                                            paint = xiaVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (giaVar.getAlpha() * alpha2 * giaVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = xiaVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (giaVar.getAlpha() * alpha22 * giaVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (giaVar.getBackground() != null) {
                                    giaVar.getBackground().setBounds((int) giaVar.getX(), (int) giaVar.getY(), giaVar.getWidth() + ((int) giaVar.getX()), giaVar.getHeight() + ((int) giaVar.getY()));
                                    giaVar.getBackground().setAlpha((int) (giaVar.getAlpha() * 255.0f));
                                    giaVar.getBackground().draw(canvas);
                                    giaVar.getBackground().setAlpha(v28.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) pl4.n(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(giaVar);
                                fia fiaVar = giaVar.L;
                                if (fiaVar != null && fiaVar.getVisibility() == 0 && giaVar.L.getImageReceiver() == null && (imageReceiver2 = giaVar.n) != null) {
                                    giaVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = k93.g.getInterpolation(igf.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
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
                    int i13 = v28.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        gia giaVar2 = (gia) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(giaVar2.getLeft(), giaVar2.getY());
                        this.k3.a = giaVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (giaVar2.getLeft() << 1);
                        int measuredHeight = giaVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            yha yhaVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = yhaVar.b;
                            if (arrayList4 != null) {
                                yhaVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) yhaVar.b.get(0);
                                    if (view.getY() > (yhaVar.e.getHeight() - yhaVar.e.getPaddingBottom()) - view.getHeight()) {
                                        yhaVar.c = (igf.a((-((view.getY() - yhaVar.e.getHeight()) + yhaVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (yu5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                zha zhaVar = yhaVar.e;
                                int i14 = 0;
                                while (i14 < yhaVar.b.size()) {
                                    gia giaVar3 = (gia) yhaVar.b.get(i14);
                                    if (!giaVar3.b) {
                                        boolean z6 = giaVar3.a;
                                        xia xiaVar4 = zhaVar.n3;
                                        if (z6) {
                                            premiumStar = xiaVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                giaVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (xiaVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                xia xiaVar5 = zhaVar.n3;
                                                if (elapsedRealtime2 - xiaVar5.U1 < xiaVar5.e()) {
                                                    xia xiaVar6 = zhaVar.n3;
                                                    if (xiaVar6.S1 >= 0 && xiaVar6.T1 >= 0 && xiaVar6.U1 > j3) {
                                                        int U = RecyclerView.U(giaVar3);
                                                        xia xiaVar7 = zhaVar.n3;
                                                        int i15 = xiaVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = xiaVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = cn.s(igf.a((SystemClock.elapsedRealtime() - zhaVar.n3.U1) / xiaVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!giaVar3.r || giaVar3.S) {
                                                            imageReceiver = giaVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (giaVar3.e != null) {
                                                                Drawable drawable3 = giaVar3.H;
                                                                rn rnVar = drawable3 instanceof rn ? (rn) drawable3 : null;
                                                                if (rnVar != null && (imageReceiver = rnVar.k) != null) {
                                                                    rnVar.setAlpha((int) (alpha * 255.0f));
                                                                    giaVar3.setDrawable(rnVar);
                                                                    giaVar3.H.setColorFilter(zhaVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = v28.d4;
                                                        }
                                                        xia xiaVar8 = zhaVar.n3;
                                                        imageReceiver.Q((xiaVar8.P1 || (xiaVar8.Q1 && giaVar3.N)) ? false : true);
                                                        if (giaVar3.N) {
                                                            imageReceiver.p0(0);
                                                        } else {
                                                            imageReceiver.p0(cn.M(4.0f));
                                                        }
                                                        giaVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            giaVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (giaVar3.n.l() == null) {
                                                            giaVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = v28.d4;
                                                    }
                                                }
                                            }
                                            alpha = giaVar3.getAlpha() * 1.0f;
                                            if (giaVar3.r) {
                                            }
                                            imageReceiver = giaVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            xia xiaVar82 = zhaVar.n3;
                                            imageReceiver.Q((xiaVar82.P1 || (xiaVar82.Q1 && giaVar3.N)) ? false : true);
                                            if (giaVar3.N) {
                                            }
                                            giaVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (giaVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = v28.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = v28.d4;
                                }
                                zha zhaVar2 = yhaVar.e;
                                if (yhaVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-yhaVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < yhaVar.b.size(); i18++) {
                                        gia giaVar4 = (gia) yhaVar.b.get(i18);
                                        if (!giaVar4.b) {
                                            float scaleX = giaVar4.getScaleX();
                                            int i19 = zhaVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = giaVar4.P;
                                            if (f21 != 0.0f || (giaVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * giaVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (zhaVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                xia xiaVar9 = zhaVar2.n3;
                                                if (elapsedRealtime3 - xiaVar9.U1 < xiaVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        xia xiaVar10 = zhaVar2.n3;
                                                        if (xiaVar10.S1 >= 0 && xiaVar10.T1 >= 0 && xiaVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(giaVar4);
                                                            xia xiaVar11 = zhaVar2.n3;
                                                            int i20 = xiaVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = xiaVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = igf.a((SystemClock.elapsedRealtime() - zhaVar2.n3.U1) / xiaVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = cn.s(a, f22, f23, f24);
                                                                scaleX *= (yhaVar.d.getInterpolation(cn.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = cn.Q;
                                                            rect.set(giaVar4.getPaddingLeft() + ((int) giaVar4.getX()), giaVar4.getPaddingTop(), (giaVar4.getWidth() + ((int) giaVar4.getX())) - giaVar4.getPaddingRight(), giaVar4.getHeight() - giaVar4.getPaddingBottom());
                                                            if (!zhaVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) giaVar4.getTranslationY());
                                                            }
                                                            if (giaVar4.a) {
                                                                drawable = zhaVar2.n3.getPremiumStar();
                                                                int i23 = zhaVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(v28.d4);
                                                            } else if (giaVar4.r || giaVar4.S) {
                                                                ImageReceiver imageReceiver3 = giaVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.i0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((giaVar4.e != null || zhaVar2.n3.d0 == 13) && !giaVar4.b && (drawable = giaVar4.H) != null) {
                                                                drawable.setAlpha(v28.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = zhaVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = giaVar4.H;
                                                                if (drawable4 instanceof rn) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = yhaVar.c;
                                                            giaVar4.Q = f25;
                                                            giaVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = giaVar4.U;
                                                                if (f3 > 1.0f && (i4 = zhaVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = cn.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = zhaVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    giaVar4.getHeight();
                                                                    float f26 = yhaVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - yhaVar.c) * (1.0f - ((i18 * 2.0f) / yhaVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                yhaVar.a(canvas, drawable, giaVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                yhaVar.a(canvas, drawable, giaVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= giaVar4.getAlpha();
                                                    rect = cn.Q;
                                                    rect.set(giaVar4.getPaddingLeft() + ((int) giaVar4.getX()), giaVar4.getPaddingTop(), (giaVar4.getWidth() + ((int) giaVar4.getX())) - giaVar4.getPaddingRight(), giaVar4.getHeight() - giaVar4.getPaddingBottom());
                                                    if (!zhaVar2.n3.B1) {
                                                        rect.offset(0, (int) giaVar4.getTranslationY());
                                                    }
                                                    if (giaVar4.a) {
                                                    }
                                                    porterDuffColorFilter = zhaVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = yhaVar.c;
                                                    giaVar4.Q = f252;
                                                    giaVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = giaVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = cn.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = zhaVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    yhaVar.a(canvas, drawable, giaVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= giaVar4.getAlpha();
                                            rect = cn.Q;
                                            rect.set(giaVar4.getPaddingLeft() + ((int) giaVar4.getX()), giaVar4.getPaddingTop(), (giaVar4.getWidth() + ((int) giaVar4.getX())) - giaVar4.getPaddingRight(), giaVar4.getHeight() - giaVar4.getPaddingBottom());
                                            if (!zhaVar2.n3.B1) {
                                            }
                                            if (giaVar4.a) {
                                            }
                                            porterDuffColorFilter = zhaVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = yhaVar.c;
                                            giaVar4.Q = f2522;
                                            giaVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = giaVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = zhaVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            yhaVar.a(canvas, drawable, giaVar4, f20);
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
                                i13 = v28.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = v28.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof gia) {
                            gia giaVar5 = (gia) childAt2;
                            fia fiaVar2 = giaVar5.L;
                            if (fiaVar2 != null && fiaVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((giaVar5.getX() + giaVar5.getMeasuredWidth()) - giaVar5.L.getMeasuredWidth()), (int) ((giaVar5.getY() + giaVar5.getMeasuredHeight()) - giaVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = giaVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof rn ? ((rn) drawable5).k : giaVar5.f;
                                fia fiaVar3 = giaVar5.L;
                                if (!fiaVar3.h) {
                                    fiaVar3.setImageReceiver(imageReceiver4);
                                }
                                giaVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (giaVar5.M != null) {
                                canvas.save();
                                int M3 = cn.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((giaVar5.getX() + giaVar5.getMeasuredWidth()) - f27), (int) ((giaVar5.getY() + giaVar5.getMeasuredHeight()) - f27));
                                giaVar5.M.setBounds(0, 0, M3, M3);
                                giaVar5.M.draw(canvas);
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
                    runnable = yu5.c;
                    if (runnable == null) {
                        runnable.run();
                        yu5.c = null;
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
        int i132 = v28.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = yu5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (yu5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // un9
    public final void n1() {
        if (yu5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xia xiaVar = this.n3;
        if (this == xiaVar.l0) {
            xiaVar.Z0.H();
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xia xiaVar = this.n3;
        if (this == xiaVar.l0) {
            xiaVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
