// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z34 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final o97 h;
    public final hn n;
    public ImageReceiver r;
    public boolean s;
    public final hn w;
    public final /* synthetic */ h44 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z34(h44 h44Var, Context context) {
        super(context);
        this.x = h44Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        o97 o97Var = new o97();
        o97Var.b = this;
        this.h = o97Var;
        i83 i83Var = i83.h;
        this.n = new hn(this, 0L, 350L, i83Var);
        this.w = new hn(this, 0L, 320L, i83Var);
    }

    public final void a() {
        cn[] cnVarArr;
        h44 h44Var = this.x;
        gx gxVar = h44Var.p1;
        if (gxVar == null) {
            cnVarArr = new cn[0];
        } else {
            cn[] cnVarArr2 = new cn[gxVar.getChildCount()];
            for (int i = 0; i < gxVar.getChildCount(); i++) {
                View childAt = gxVar.getChildAt(i);
                if (childAt instanceof a44) {
                    cnVarArr2[i] = ((a44) childAt).a;
                }
            }
            cnVarArr = cnVarArr2;
        }
        h44Var.k1 = cn.update(3, this, cnVarArr, (LongSparseArray<rm>) h44Var.k1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        o97 o97Var;
        ql2 ql2Var;
        SparseArray sparseArray2;
        long j;
        im imVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        cn cnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        z34 z34Var = this;
        h44 h44Var = z34Var.x;
        ql2 ql2Var2 = h44Var.y1;
        gx gxVar = h44Var.p1;
        if (z34Var.d) {
            int u0 = j6c.u0(j6c.b5, h44Var.K0);
            Paint paint = z34Var.a;
            paint.setColor(u0);
            j6c.m(paint);
            z34Var.b.reset();
            float x0 = h44Var.x0();
            float d = z34Var.n.d(x0 <= ((float) h44Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float U1 = cm.U1(x0, 0.0f, d);
            if (z34Var.r != null) {
                float M = cm.M(140.0f);
                float M2 = cm.M(20.0f);
                if (U1 < M + M2) {
                    z34Var.s = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                z34Var.r.setAlpha(z34Var.w.d(z34Var.s));
                float alpha = z34Var.r.getAlpha();
                ImageReceiver imageReceiver = z34Var.r;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = alpha2 / 2.0f;
                    z34Var.r.h0((z34Var.getWidth() / 2.0f) - f6, ((U1 - M2) - (M / 2.0f)) - f6, alpha2, alpha2);
                    z34Var.r.g(canvas);
                } else {
                    imageReceiver.J();
                    z34Var.r = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f7 = 1.0f;
            float M3 = cm.M((1.0f - d) * 14.0f);
            RectF rectF = cm.P;
            rectF.set(z34Var.getPaddingLeft(), U1, z34Var.getWidth() - z34Var.getPaddingRight(), z34Var.getBottom() + M3);
            z34Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas.drawPath(z34Var.b, paint);
            boolean z = d > 0.5f;
            Boolean bool = z34Var.c;
            if (bool == null || z != bool.booleanValue()) {
                z34Var.c = Boolean.valueOf(z);
                h44Var.E0(z);
            }
            j6c.q0.setColor(j6c.u0(j6c.rj, h44Var.K0));
            j6c.q0.setAlpha((int) (dff.a(U1 / cm.M(f), 0.0f, 1.0f) * j6c.q0.getAlpha()));
            int M4 = cm.M(36.0f);
            float M5 = U1 + cm.M(10.0f);
            rectF.set((z34Var.getMeasuredWidth() - M4) / 2, M5, (z34Var.getMeasuredWidth() + M4) / 2, cm.M(4.0f) + M5);
            canvas.drawRoundRect(rectF, cm.M(f2), cm.M(f2), j6c.q0);
            h44Var.r1.setVisibility((gxVar.canScrollVertically(1) || h44Var.u1.getVisibility() == 0) ? 0 : 4);
            if (gxVar != null) {
                canvas.save();
                canvas.translate(gxVar.getLeft(), gxVar.getY() + 0.0f);
                canvas.clipRect(0, 0, gxVar.getWidth(), gxVar.getHeight());
                float f8 = 255.0f;
                canvas.saveLayerAlpha(0.0f, 0.0f, gxVar.getWidth(), gxVar.getHeight(), (int) (gxVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = z34Var.e;
                    int size = sparseArray.size();
                    arrayList = z34Var.f;
                    if (i >= size) {
                        break;
                    }
                    ArrayList arrayList2 = (ArrayList) sparseArray.valueAt(i);
                    arrayList2.clear();
                    arrayList.add(arrayList2);
                    i++;
                }
                sparseArray.clear();
                int i2 = 0;
                while (i2 < gxVar.getChildCount()) {
                    View childAt = gxVar.getChildAt(i2);
                    if (childAt instanceof a44) {
                        a44 a44Var = (a44) childAt;
                        if (a44Var.isPressed()) {
                            float f9 = a44Var.c;
                            if (f9 != f7) {
                                a44Var.c = Utilities.i(f9 + 0.16f, f7, f5);
                                a44Var.invalidate();
                            }
                        }
                        if (h44Var.k1 == null || (cnVar = a44Var.a) == null) {
                            f3 = f7;
                        } else {
                            f3 = f7;
                            rm rmVar = (rm) h44Var.k1.get(cnVar.getDocumentId());
                            if (rmVar != null) {
                                int u02 = j6c.u0(j6c.A6, h44Var.K0);
                                if (u02 != h44Var.N1 || (porterDuffColorFilter2 = h44Var.M1) == null) {
                                    h44Var.N1 = u02;
                                    f4 = f8;
                                    porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    h44Var.M1 = porterDuffColorFilter2;
                                } else {
                                    f4 = f8;
                                }
                                rmVar.setColorFilter(porterDuffColorFilter2);
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList3 == null) {
                                    arrayList3 = !arrayList.isEmpty() ? (ArrayList) nk4.n(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList3);
                                }
                                arrayList3.add(a44Var);
                            }
                        }
                        f4 = f8;
                    } else {
                        f3 = f7;
                        f4 = f8;
                        canvas.save();
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                    i2++;
                    f7 = f3;
                    f8 = f4;
                    f5 = 0.0f;
                }
                float f10 = f7;
                float f11 = f8;
                long currentTimeMillis = System.currentTimeMillis();
                int i3 = 0;
                while (true) {
                    int size2 = sparseArray.size();
                    o97Var = z34Var.h;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList4.get(0);
                    o97Var.a = arrayList4;
                    canvas.save();
                    canvas.translate(0.0f, view.getY() + view.getPaddingTop());
                    h44 h44Var2 = ((z34) o97Var.b).x;
                    if (((ArrayList) o97Var.a) != null) {
                        int i4 = 0;
                        while (i4 < ((ArrayList) o97Var.a).size()) {
                            a44 a44Var2 = (a44) ((ArrayList) o97Var.a).get(i4);
                            cn cnVar2 = a44Var2.a;
                            if (cnVar2 == null) {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                                ql2Var = ql2Var2;
                            } else {
                                ql2Var = ql2Var2;
                                rm rmVar2 = (rm) h44Var2.k1.get(cnVar2.getDocumentId());
                                if (rmVar2 == null || (imVar = rmVar2.k) == null) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                } else {
                                    if (rmVar2.g == 8) {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = 0;
                                    } else {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = j;
                                    }
                                    if (imVar.x() != null) {
                                        rmVar2.k.x().R(j2);
                                    }
                                    if (rmVar2.k.l() != null) {
                                        rmVar2.k.l().D(j2);
                                    }
                                    int u03 = j6c.u0(j6c.A6, h44Var2.K0);
                                    if (u03 != h44Var2.N1 || (porterDuffColorFilter = h44Var2.M1) == null) {
                                        h44Var2.N1 = u03;
                                        porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                        h44Var2.M1 = porterDuffColorFilter;
                                    }
                                    rmVar2.setColorFilter(porterDuffColorFilter);
                                    rmVar2.setAlpha((int) (a44Var2.getAlpha() * f11));
                                    float width = ((a44Var2.getWidth() - a44Var2.getPaddingLeft()) - a44Var2.getPaddingRight()) / f2;
                                    float height = ((a44Var2.getHeight() - a44Var2.getPaddingTop()) - a44Var2.getPaddingBottom()) / f2;
                                    float right = (a44Var2.getRight() + a44Var2.getLeft()) / f2;
                                    float paddingTop = a44Var2.getPaddingTop() + height;
                                    float f12 = a44Var2.c;
                                    float f13 = f12 != 0.0f ? (((f10 - f12) * 0.2f) + 0.8f) * f10 : f10;
                                    rmVar2.setBounds((int) (right - ((a44Var2.getScaleX() * width) * f13)), (int) (paddingTop - ((a44Var2.getScaleY() * height) * f13)), (int) ((a44Var2.getScaleX() * width * f13) + right), (int) ((a44Var2.getScaleY() * height * f13) + paddingTop));
                                    rmVar2.draw(canvas);
                                }
                            }
                            i4++;
                            sparseArray = sparseArray2;
                            ql2Var2 = ql2Var;
                            currentTimeMillis = j;
                        }
                    }
                    canvas.restore();
                    i3++;
                    z34Var = this;
                    sparseArray = sparseArray;
                    ql2Var2 = ql2Var2;
                    currentTimeMillis = currentTimeMillis;
                }
                ql2 ql2Var3 = ql2Var2;
                o97Var.a = null;
                canvas.restore();
                canvas.restore();
                if (gxVar.getAlpha() < f10) {
                    int width2 = getWidth() / 2;
                    int height2 = (getHeight() + ((int) M5)) / 2;
                    int M6 = cm.M(16.0f);
                    ql2Var3.setAlpha((int) ((f10 - gxVar.getAlpha()) * f11));
                    ql2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                    ql2Var3.draw(canvas);
                    invalidate();
                }
            }
            super.dispatchDraw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            h44 h44Var = this.x;
            if (y < h44Var.x0() - cm.M(6.0f)) {
                h44Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = false;
        cn.release(this, (LongSparseArray<rm>) this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}
