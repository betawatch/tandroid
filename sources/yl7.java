// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class yl7 extends FrameLayout {
    public final RectF E;
    public final Paint F;
    public final RectF G;
    public final RectF H;
    private final Path I;
    public boolean J;
    public final mm K;
    public mob L;
    private final Path M;
    public boolean N;
    public final xl0 a;
    public final wa b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final qg7 h;
    public final w41 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public mob x;
    private final Path y;

    /* JADX WARN: Type inference failed for: r5v0, types: [tl7] */
    public yl7(Activity activity, j63 j63Var, tl0 tl0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final meb mebVar = (meb) this;
        this.h = new qg7(mebVar, (byte) 2);
        this.n = new w41(this);
        this.r = new RectF();
        this.s = new RectF();
        final byte b = 1;
        Paint paint = new Paint(1);
        this.w = paint;
        Path path = new Path();
        this.y = path;
        this.E = new RectF();
        this.F = new Paint(1);
        this.G = new RectF();
        this.H = new RectF();
        this.I = new Path();
        this.K = new mm(this, 0L, 320L, v43.h);
        this.M = new Path();
        this.N = true;
        path.rewind();
        path.moveTo(-hl.M(4.33f), -hl.M(4.33f));
        path.lineTo(hl.M(4.33f), hl.M(4.33f));
        path.moveTo(-hl.M(4.33f), hl.M(4.33f));
        path.lineTo(hl.M(4.33f), -hl.M(4.33f));
        final byte b2 = 0;
        this.a = new xl0(tl0Var, this, 0, !mebVar.P.s0.c());
        setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(44.0f));
        wa waVar = new wa(mebVar, activity, wec.t0, (tl7) new ggc() { // from class: tl7
            @Override // ggc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                int i = 0;
                meb mebVar2 = mebVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jdc jdcVar = (jdc) obj2;
                        jdcVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < mebVar2.d.size(); i3++) {
                            Integer num = (Integer) mebVar2.d.get(i3);
                            int intValue = num.intValue();
                            zbb zbbVar = (zbb) mebVar2.c.get(intValue);
                            int i4 = wl7.b;
                            acc K = acc.K(wl7.class);
                            K.d = intValue;
                            K.H = zbbVar;
                            K.A = i2;
                            K.L(mebVar2.f == intValue);
                            K.f = mebVar2.e.contains(num);
                            K.E = new w0(mebVar2, intValue, (byte) 12);
                            arrayList.add(K);
                            if (mebVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        jdcVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        mebVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            mebVar2.d.add(Integer.valueOf(((acc) obj3).d));
                        }
                        hl.e0(mebVar2.b, new uk7(mebVar2, (byte) 1));
                        break;
                }
            }
        }, new fp6(mebVar, (byte) 14), j63Var);
        this.b = waVar;
        waVar.g3.r = false;
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        waVar.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        addView(waVar, rwe.e(-2, lq7.E1, 85));
        waVar.C1(true);
        waVar.H1(new ggc() { // from class: tl7
            @Override // ggc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                int i = 0;
                meb mebVar2 = mebVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jdc jdcVar = (jdc) obj2;
                        jdcVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < mebVar2.d.size(); i3++) {
                            Integer num = (Integer) mebVar2.d.get(i3);
                            int intValue = num.intValue();
                            zbb zbbVar = (zbb) mebVar2.c.get(intValue);
                            int i4 = wl7.b;
                            acc K = acc.K(wl7.class);
                            K.d = intValue;
                            K.H = zbbVar;
                            K.A = i2;
                            K.L(mebVar2.f == intValue);
                            K.f = mebVar2.e.contains(num);
                            K.E = new w0(mebVar2, intValue, (byte) 12);
                            arrayList.add(K);
                            if (mebVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        jdcVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        mebVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            mebVar2.d.add(Integer.valueOf(((acc) obj3).d));
                        }
                        hl.e0(mebVar2.b, new uk7(mebVar2, (byte) 1));
                        break;
                }
            }
        }, true);
        d(false, false);
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
    }

    public abstract void a(xl0 xl0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        if (f2 < 1.0f) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((meb) this).P.s0.c();
        Paint paint = this.F;
        xl0 xl0Var = this.a;
        if (c) {
            a(xl0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = xl0Var.d();
            if (d[1] == null) {
                paint.setAlpha(128);
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                Paint paint2 = d[0];
                if (paint2 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint2);
                }
                Paint paint3 = d[1];
                if (paint3 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint3);
                }
                paint.setAlpha((int) (f2 * 51.0f));
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        }
        if (f2 < 1.0f) {
            canvas.restore();
        }
    }

    public final int c(int i) {
        if (!this.d.contains(Integer.valueOf(i))) {
            return -1;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < Math.min(i, this.c.size()); i3++) {
            if (this.d.contains(Integer.valueOf(i3))) {
                i2++;
            }
        }
        return i2;
    }

    public final void d(boolean z, boolean z2) {
        if (this.N != z) {
            this.N = z;
            wa waVar = this.b;
            waVar.animate().cancel();
            if (z2) {
                waVar.setVisibility(0);
                tn8.t(waVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.65f).scaleY(z ? 1.0f : 0.65f).setListener(new jg4((byte) 16, this, z)).setUpdateListener(new gi4((Object) this, (byte) 26)), v43.h, 360L);
            } else {
                waVar.setVisibility(z ? 0 : 8);
                waVar.setAlpha(z ? 1.0f : 0.0f);
                waVar.setScaleX(z ? 1.0f : 0.65f);
                waVar.setScaleY(z ? 1.0f : 0.65f);
                invalidate();
            }
            if (z && this.J) {
                this.J = false;
                invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float a = this.n.a(0.1f);
        canvas.save();
        float width = getWidth() - hl.M(42.0f);
        float height = getHeight() - hl.M(34.0f);
        float width2 = getWidth() - hl.M(12.0f);
        float height2 = getHeight() - hl.M(4.0f);
        RectF rectF = this.r;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-hl.M(8.0f), -hl.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        float M = hl.M(2.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(M);
        paint.setAlpha(lq7.d4);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - hl.M(0.9f), paint);
        mob mobVar = this.x;
        wa waVar = this.b;
        if (mobVar != null) {
            mobVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - hl.M(0.6f), 1.0f - waVar.getAlpha(), -1, canvas);
        }
        if (waVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (waVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.L != null) {
            float d = this.K.d(this.J);
            if (d > 0.0f) {
                float S1 = hl.S1(0.6f, 1.0f, d);
                float j = this.L.j() + hl.M(11.0f) + hl.M(11.0f);
                float M2 = hl.M(32.0f);
                float f = rectF.right - j;
                float M3 = (rectF.top - hl.M(9.66f)) - M2;
                float f2 = rectF.right;
                float M4 = rectF.top - hl.M(9.66f);
                RectF rectF3 = this.G;
                rectF3.set(f, M3, f2, M4);
                rectF3.set(rectF3.right - (rectF3.width() * S1), rectF3.bottom - (rectF3.height() * S1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - d) * hl.M(4.0f));
                this.I.rewind();
                float M5 = hl.M(8.0f);
                float f3 = rectF3.left;
                float f4 = rectF3.top;
                RectF rectF4 = this.H;
                rectF4.set(f3, f4, f3 + M5, f4 + M5);
                this.I.arcTo(rectF4, 180.0f, 90.0f, false);
                float f5 = rectF3.right;
                float f6 = rectF3.top;
                rectF4.set(f5 - M5, f6, f5, f6 + M5);
                this.I.arcTo(rectF4, 270.0f, 90.0f, false);
                float f7 = rectF3.right;
                float f8 = rectF3.bottom;
                rectF4.set(f7 - M5, f8 - M5, f7, f8);
                this.I.arcTo(rectF4, 0.0f, 90.0f, false);
                this.I.lineTo(rectF3.right - hl.M(8.0f), rectF3.bottom);
                this.I.lineTo(rectF3.right - hl.M(14.5f), rectF3.bottom + hl.M(5.66f));
                this.I.lineTo(rectF3.right - hl.M(21.0f), rectF3.bottom);
                float f9 = rectF3.left;
                float f10 = rectF3.bottom;
                rectF4.set(f9, f10 - M5, f9 + M5, f10);
                this.I.arcTo(rectF4, 90.0f, 90.0f, false);
                this.I.close();
                rectF3.bottom += hl.M(5.66f);
                canvas.save();
                canvas.clipPath(this.I);
                b(canvas, rectF3, M5, d);
                canvas.restore();
                canvas.save();
                canvas.scale(S1, S1, rectF3.right, rectF3.bottom);
                this.L.c((rectF.right - j) + hl.M(11.0f), (rectF.top - hl.M(9.66f)) - (M2 / 2.0f), d, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wa waVar = this.b;
        if (view != waVar) {
            return super.drawChild(canvas, view, j);
        }
        float x = waVar.getX();
        float y = waVar.getY();
        float x2 = waVar.getX() + waVar.getWidth();
        float y2 = waVar.getY() + waVar.getHeight();
        RectF rectF = this.E;
        rectF.set(x, y, x2, y2);
        hl.f3(rectF, waVar.getScaleX(), waVar.getPivotX() + waVar.getX(), waVar.getPivotY() + waVar.getY());
        b(canvas, rectF, hl.M(10.0f), waVar.getAlpha());
        this.M.rewind();
        this.M.addRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.M);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wa waVar = this.b;
        waVar.setPivotX(waVar.getWidth() - hl.M(15.0f));
        waVar.setPivotY(waVar.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(176.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        w41 w41Var = this.n;
        if (action == 0) {
            w41Var.c(contains);
            if (this.N && !contains) {
                if (!this.E.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                w41Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (w41Var.i) {
                d(!this.N, true);
            }
            w41Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            w41Var.c(false);
        }
        return w41Var.i || super.onTouchEvent(motionEvent);
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        hl.e0(this.b, new jq0(this, i, (byte) 2));
    }
}
