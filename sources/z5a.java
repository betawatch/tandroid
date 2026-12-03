// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class z5a extends lc9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final /* synthetic */ x6a m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5a(x6a x6aVar, Context context) {
        super(context, null);
        this.m3 = x6aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(ol.M(4.0f));
        uub.l(this, 20, wtb.i6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((y5a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((dm) r1).c() != false) goto L10;
     */
    @Override // lc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L0(View view, float f, float f2) {
        if (view instanceof g6a) {
            g6a g6aVar = (g6a) view;
            if (!g6aVar.a) {
                Drawable drawable = g6aVar.F;
                if (drawable instanceof dm) {
                }
            }
            setSelectorDrawableColor(lo2.o(this.m3.g1, 30));
            return true;
        }
        uub.l(this, 20, wtb.i6, this.o2);
        return true;
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        y5a y5aVar;
        int i;
        View view;
        Paint paint;
        ArrayList arrayList3;
        ImageReceiver imageReceiver;
        boolean z;
        float f;
        boolean z2;
        float f2;
        Canvas canvas2 = canvas;
        if (getVisibility() == 0) {
            this.k3 = false;
            int saveCount = canvas2.getSaveCount();
            x6a x6aVar = this.m3;
            int i2 = x6aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    lv2 lv2Var = this.n2;
                    if (lv2Var != null) {
                        lv2Var.accept(canvas2);
                    }
                    this.C1.draw(canvas2);
                    canvas2.restore();
                }
            }
            int i4 = 0;
            while (true) {
                sparseArray = this.f3;
                int size = sparseArray.size();
                arrayList = this.g3;
                if (i4 >= size) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i4);
                arrayList4.clear();
                arrayList.add(arrayList4);
                i4++;
            }
            sparseArray.clear();
            boolean z3 = x6aVar.R1 > 0 && SystemClock.elapsedRealtime() - x6aVar.R1 < x6aVar.e() && x6aVar.O1 != null && x6aVar.P1 >= 0;
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof g6a) {
                        g6a g6aVar = (g6a) childAt;
                        x6a x6aVar2 = g6aVar.W;
                        int i6 = x6aVar2.a0;
                        if (g6aVar.isPressed()) {
                            float f3 = g6aVar.O;
                            if (f3 != 1.0f && i6 != i3) {
                                g6aVar.O = Utilities.i(f3 + 0.16f, 1.0f, 0.0f);
                                g6aVar.invalidate();
                            }
                        }
                        int i7 = g6aVar.c;
                        int y = x6aVar.y1 ? (int) childAt.getY() : childAt.getTop();
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(y);
                        canvas2.save();
                        canvas2.translate(g6aVar.getX(), g6aVar.getY());
                        if (g6aVar.x != null) {
                            p5b collectionParticles = x6aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, g6aVar.getWidth(), g6aVar.getHeight());
                            if (z5) {
                                z = z5;
                            } else {
                                collectionParticles.d();
                                z = true;
                            }
                            canvas2.save();
                            if (i7 % 6 == 2) {
                                f = -1.0f;
                                f2 = -1.0f;
                                z2 = z;
                            } else {
                                f = 1.0f;
                                z2 = z;
                                f2 = 1.0f;
                            }
                            view = childAt;
                            canvas2.scale(f2, f, g6aVar.getWidth() / 2.0f, g6aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, g6aVar.getWidth() / 2.0f, g6aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, g6aVar.x.intValue());
                            canvas2.restore();
                            z4 = z2;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = g6aVar.M;
                        if ((z6 || g6aVar.N || g6aVar.T > 0.0f) && !g6aVar.b) {
                            if (z6 || g6aVar.N) {
                                float f4 = g6aVar.S;
                                if (f4 < 1.0f) {
                                    g6aVar.S = ((1000.0f / ol.r) / 240.0f) + f4;
                                    invalidate();
                                }
                            }
                            if (!g6aVar.M && !g6aVar.N) {
                                float f5 = g6aVar.S;
                                if (f5 > 0.0f) {
                                    g6aVar.S = f5 - ((1000.0f / ol.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            g6aVar.T = Utilities.i(g6aVar.M ? j63.h.getInterpolation(g6aVar.S) : 1.0f - j63.h.getInterpolation(1.0f - g6aVar.S), 1.0f, 0.0f);
                            int M = ol.M(i6 == 6 ? 1.5f : 1.0f);
                            int M2 = ol.M(i6 == 6 ? 6.0f : 4.0f);
                            RectF rectF = ol.P;
                            rectF.set(0.0f, 0.0f, g6aVar.getMeasuredWidth(), g6aVar.getMeasuredHeight());
                            float f6 = M;
                            rectF.inset(f6, f6);
                            if (!g6aVar.a) {
                                Drawable drawable = g6aVar.F;
                                if (!(drawable instanceof dm) || !((dm) drawable).c()) {
                                    paint = x6aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (g6aVar.getAlpha() * alpha * g6aVar.T));
                                    float f7 = M2;
                                    canvas2.drawRoundRect(rectF, f7, f7, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = x6aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (g6aVar.getAlpha() * alpha2 * g6aVar.T));
                            float f72 = M2;
                            canvas2.drawRoundRect(rectF, f72, f72, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (g6aVar.getBackground() != null) {
                            g6aVar.getBackground().setBounds((int) g6aVar.getX(), (int) g6aVar.getY(), g6aVar.getWidth() + ((int) g6aVar.getX()), g6aVar.getHeight() + ((int) g6aVar.getY()));
                            g6aVar.getBackground().setAlpha((int) (g6aVar.getAlpha() * 255.0f));
                            g6aVar.getBackground().draw(canvas2);
                            g6aVar.getBackground().setAlpha(ds7.d4);
                        }
                        if (arrayList5 == null) {
                            arrayList3 = !arrayList.isEmpty() ? (ArrayList) ig4.l(1, arrayList) : new ArrayList();
                            sparseArray.put(y, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(g6aVar);
                        f6a f6aVar = g6aVar.K;
                        if (f6aVar != null && f6aVar.getVisibility() == 0 && g6aVar.K.getImageReceiver() == null && (imageReceiver = g6aVar.r) != null) {
                            g6aVar.K.setImageReceiver(imageReceiver);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z3 && view != null && RecyclerView.S(view) == x6aVar.P1 - 1) {
                        float interpolation = j63.g.getInterpolation(yze.a((SystemClock.elapsedRealtime() - x6aVar.R1) / 200.0f, 0.0f, 1.0f));
                        if (interpolation < 1.0f) {
                            float f8 = 1.0f - interpolation;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f8 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f9 = (f8 * 0.5f) + 0.5f;
                            canvas2.scale(f9, f9, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            x6aVar.O1.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    i5 = i + 1;
                    z4 = z7;
                    i3 = 14;
                }
            }
            ArrayList arrayList6 = this.j3;
            arrayList6.clear();
            ArrayList arrayList7 = this.i3;
            arrayList6.addAll(arrayList7);
            arrayList7.clear();
            long currentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                int size2 = sparseArray.size();
                arrayList2 = this.h3;
                if (i8 >= size2) {
                    break;
                }
                ArrayList arrayList8 = (ArrayList) sparseArray.valueAt(i8);
                g6a g6aVar2 = (g6a) arrayList8.get(0);
                int S = RecyclerView.S(g6aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList6.size()) {
                        y5aVar = null;
                        break;
                    } else {
                        if (((y5a) arrayList6.get(i9)).N == S) {
                            y5aVar = (y5a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    }
                }
                if (y5aVar == null) {
                    if (arrayList2.isEmpty()) {
                        y5aVar = new y5a(this);
                        y5aVar.l(7);
                    } else {
                        y5aVar = (y5a) ig4.l(1, arrayList2);
                    }
                    y5aVar.N = S;
                    y5aVar.e();
                }
                arrayList7.add(y5aVar);
                y5aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(g6aVar2.getLeft(), g6aVar2.getY());
                y5aVar.O = g6aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (g6aVar2.getLeft() << 1);
                int measuredHeight = g6aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    y5aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((y5a) arrayList6.get(i10));
                    ((y5a) arrayList6.get(i10)).P = null;
                    ((y5a) arrayList6.get(i10)).k();
                } else {
                    ((y5a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof g6a) {
                    g6a g6aVar3 = (g6a) childAt2;
                    f6a f6aVar2 = g6aVar3.K;
                    if (f6aVar2 != null && f6aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((g6aVar3.getX() + g6aVar3.getMeasuredWidth()) - g6aVar3.K.getMeasuredWidth()), (int) ((g6aVar3.getY() + g6aVar3.getMeasuredHeight()) - g6aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = g6aVar3.F;
                        ImageReceiver imageReceiver2 = drawable2 instanceof dm ? ((dm) drawable2).k : g6aVar3.h;
                        f6a f6aVar3 = g6aVar3.K;
                        if (!f6aVar3.h) {
                            f6aVar3.setImageReceiver(imageReceiver2);
                        }
                        g6aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (g6aVar3.L != null) {
                        canvas2.save();
                        int M3 = ol.M(17.0f);
                        float f10 = M3;
                        canvas2.translate((int) ((g6aVar3.getX() + g6aVar3.getMeasuredWidth()) - f10), (int) ((g6aVar3.getY() + g6aVar3.getMeasuredHeight()) - f10));
                        g6aVar3.L.setBounds(0, 0, M3, M3);
                        g6aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != x6aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = lm5.c;
            if (runnable != null) {
                runnable.run();
                lm5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lm5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override // lc9
    public final void m1() {
        if (lm5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x6a x6aVar = this.m3;
        if (this == x6aVar.i0) {
            x6aVar.W0.I();
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x6a x6aVar = this.m3;
        if (this == x6aVar.i0) {
            x6aVar.W0.K();
        }
        G1(this.h3);
        G1(this.i3);
        G1(this.j3);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
