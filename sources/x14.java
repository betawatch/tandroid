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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x14 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final c57 h;
    public final sn n;
    public ImageReceiver r;
    public boolean s;
    public final sn w;
    public final /* synthetic */ f24 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x14(f24 f24Var, Context context) {
        super(context);
        this.x = f24Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new c57(this);
        i63 i63Var = i63.h;
        this.n = new sn(this, 0L, 350L, i63Var);
        this.w = new sn(this, 0L, 320L, i63Var);
    }

    public final void a() {
        nn[] nnVarArr;
        f24 f24Var = this.x;
        qx qxVar = f24Var.p1;
        if (qxVar == null) {
            nnVarArr = new nn[0];
        } else {
            nn[] nnVarArr2 = new nn[qxVar.getChildCount()];
            for (int i = 0; i < qxVar.getChildCount(); i++) {
                View childAt = qxVar.getChildAt(i);
                if (childAt instanceof y14) {
                    nnVarArr2[i] = ((y14) childAt).a;
                }
            }
            nnVarArr = nnVarArr2;
        }
        f24Var.k1 = nn.update(3, this, nnVarArr, (LongSparseArray<cn>) f24Var.k1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        c57 c57Var;
        yj2 yj2Var;
        SparseArray sparseArray2;
        long j;
        tm tmVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        nn nnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        x14 x14Var = this;
        f24 f24Var = x14Var.x;
        yj2 yj2Var2 = f24Var.y1;
        qx qxVar = f24Var.p1;
        if (x14Var.d) {
            int u0 = yle.u0(yle.b5, f24Var.K0);
            Paint paint = x14Var.a;
            paint.setColor(u0);
            yle.m(paint);
            x14Var.b.reset();
            float z0 = f24Var.z0();
            float e = x14Var.n.e(z0 <= ((float) f24Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float V1 = nm.V1(z0, 0.0f, e);
            if (x14Var.r != null) {
                float M = nm.M(140.0f);
                float M2 = nm.M(20.0f);
                if (V1 < M + M2) {
                    x14Var.s = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                x14Var.r.setAlpha(x14Var.w.e(x14Var.s));
                float alpha = x14Var.r.getAlpha();
                ImageReceiver imageReceiver = x14Var.r;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = alpha2 / 2.0f;
                    x14Var.r.g0((x14Var.getWidth() / 2.0f) - f6, ((V1 - M2) - (M / 2.0f)) - f6, alpha2, alpha2);
                    x14Var.r.g(canvas);
                } else {
                    imageReceiver.J();
                    x14Var.r = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f7 = 1.0f;
            float M3 = nm.M((1.0f - e) * 14.0f);
            RectF rectF = nm.P;
            rectF.set(x14Var.getPaddingLeft(), V1, x14Var.getWidth() - x14Var.getPaddingRight(), x14Var.getBottom() + M3);
            x14Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas.drawPath(x14Var.b, paint);
            boolean z = e > 0.5f;
            Boolean bool = x14Var.c;
            if (bool == null || z != bool.booleanValue()) {
                x14Var.c = Boolean.valueOf(z);
                f24Var.F0(z);
            }
            yle.q0.setColor(yle.u0(yle.rj, f24Var.K0));
            yle.q0.setAlpha((int) (mvh.a(V1 / nm.M(f), 0.0f, 1.0f) * yle.q0.getAlpha()));
            int M4 = nm.M(36.0f);
            float M5 = V1 + nm.M(10.0f);
            rectF.set((x14Var.getMeasuredWidth() - M4) / 2, M5, (x14Var.getMeasuredWidth() + M4) / 2, nm.M(4.0f) + M5);
            canvas.drawRoundRect(rectF, nm.M(f2), nm.M(f2), yle.q0);
            f24Var.r1.setVisibility((qxVar.canScrollVertically(1) || f24Var.u1.getVisibility() == 0) ? 0 : 4);
            if (qxVar != null) {
                canvas.save();
                canvas.translate(qxVar.getLeft(), qxVar.getY() + 0.0f);
                canvas.clipRect(0, 0, qxVar.getWidth(), qxVar.getHeight());
                float f8 = 255.0f;
                canvas.saveLayerAlpha(0.0f, 0.0f, qxVar.getWidth(), qxVar.getHeight(), (int) (qxVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = x14Var.e;
                    int size = sparseArray.size();
                    arrayList = x14Var.f;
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
                while (i2 < qxVar.getChildCount()) {
                    View childAt = qxVar.getChildAt(i2);
                    if (childAt instanceof y14) {
                        y14 y14Var = (y14) childAt;
                        if (y14Var.isPressed()) {
                            float f9 = y14Var.c;
                            if (f9 != f7) {
                                y14Var.c = Utilities.i(f9 + 0.16f, f7, f5);
                                y14Var.invalidate();
                            }
                        }
                        if (f24Var.k1 == null || (nnVar = y14Var.a) == null) {
                            f3 = f7;
                        } else {
                            f3 = f7;
                            cn cnVar = (cn) f24Var.k1.get(nnVar.getDocumentId());
                            if (cnVar != null) {
                                int u02 = yle.u0(yle.A6, f24Var.K0);
                                if (u02 != f24Var.N1 || (porterDuffColorFilter2 = f24Var.M1) == null) {
                                    f24Var.N1 = u02;
                                    f4 = f8;
                                    porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    f24Var.M1 = porterDuffColorFilter2;
                                } else {
                                    f4 = f8;
                                }
                                cnVar.setColorFilter(porterDuffColorFilter2);
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList3 == null) {
                                    arrayList3 = !arrayList.isEmpty() ? (ArrayList) sh4.n(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList3);
                                }
                                arrayList3.add(y14Var);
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
                    c57Var = x14Var.h;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList4.get(0);
                    c57Var.b = arrayList4;
                    canvas.save();
                    canvas.translate(0.0f, view.getY() + view.getPaddingTop());
                    f24 f24Var2 = ((x14) c57Var.c).x;
                    if (((ArrayList) c57Var.b) != null) {
                        int i4 = 0;
                        while (i4 < ((ArrayList) c57Var.b).size()) {
                            y14 y14Var2 = (y14) ((ArrayList) c57Var.b).get(i4);
                            nn nnVar2 = y14Var2.a;
                            if (nnVar2 == null) {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                                yj2Var = yj2Var2;
                            } else {
                                yj2Var = yj2Var2;
                                cn cnVar2 = (cn) f24Var2.k1.get(nnVar2.getDocumentId());
                                if (cnVar2 == null || (tmVar = cnVar2.k) == null) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                } else {
                                    if (cnVar2.g == 8) {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = 0;
                                    } else {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = j;
                                    }
                                    if (tmVar.x() != null) {
                                        cnVar2.k.x().R(j2);
                                    }
                                    if (cnVar2.k.l() != null) {
                                        cnVar2.k.l().D(j2);
                                    }
                                    int u03 = yle.u0(yle.A6, f24Var2.K0);
                                    if (u03 != f24Var2.N1 || (porterDuffColorFilter = f24Var2.M1) == null) {
                                        f24Var2.N1 = u03;
                                        porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                        f24Var2.M1 = porterDuffColorFilter;
                                    }
                                    cnVar2.setColorFilter(porterDuffColorFilter);
                                    cnVar2.setAlpha((int) (y14Var2.getAlpha() * f11));
                                    float width = ((y14Var2.getWidth() - y14Var2.getPaddingLeft()) - y14Var2.getPaddingRight()) / f2;
                                    float height = ((y14Var2.getHeight() - y14Var2.getPaddingTop()) - y14Var2.getPaddingBottom()) / f2;
                                    float right = (y14Var2.getRight() + y14Var2.getLeft()) / f2;
                                    float paddingTop = y14Var2.getPaddingTop() + height;
                                    float f12 = y14Var2.c;
                                    float f13 = f12 != 0.0f ? (((f10 - f12) * 0.2f) + 0.8f) * f10 : f10;
                                    cnVar2.setBounds((int) (right - ((y14Var2.getScaleX() * width) * f13)), (int) (paddingTop - ((y14Var2.getScaleY() * height) * f13)), (int) ((y14Var2.getScaleX() * width * f13) + right), (int) ((y14Var2.getScaleY() * height * f13) + paddingTop));
                                    cnVar2.draw(canvas);
                                }
                            }
                            i4++;
                            sparseArray = sparseArray2;
                            yj2Var2 = yj2Var;
                            currentTimeMillis = j;
                        }
                    }
                    canvas.restore();
                    i3++;
                    x14Var = this;
                    sparseArray = sparseArray;
                    yj2Var2 = yj2Var2;
                    currentTimeMillis = currentTimeMillis;
                }
                yj2 yj2Var3 = yj2Var2;
                c57Var.b = null;
                canvas.restore();
                canvas.restore();
                if (qxVar.getAlpha() < f10) {
                    int width2 = getWidth() / 2;
                    int height2 = (getHeight() + ((int) M5)) / 2;
                    int M6 = nm.M(16.0f);
                    yj2Var3.setAlpha((int) ((f10 - qxVar.getAlpha()) * f11));
                    yj2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                    yj2Var3.draw(canvas);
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
            f24 f24Var = this.x;
            if (y < f24Var.z0() - nm.M(6.0f)) {
                f24Var.dismiss();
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
        nn.release(this, (LongSparseArray<cn>) this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}
