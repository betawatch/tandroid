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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class zo7 extends FrameLayout {
    public final RectF E;
    public final Paint F;
    public final RectF G;
    public final RectF H;
    private final Path I;
    public boolean J;
    public final fn K;
    public ysb L;
    private final Path M;
    public boolean N;
    public final gn0 a;
    public final ya b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final qa7 h;
    public final e61 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public ysb x;
    private final Path y;

    /* JADX WARN: Type inference failed for: r5v0, types: [uo7] */
    public zo7(Activity activity, e83 e83Var, cn0 cn0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final xib xibVar = (xib) this;
        this.h = new qa7(xibVar, (byte) 7);
        this.n = new e61(this);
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
        this.K = new fn(this, 0L, 320L, r63.h);
        this.M = new Path();
        this.N = true;
        path.rewind();
        path.moveTo(-am.M(4.33f), -am.M(4.33f));
        path.lineTo(am.M(4.33f), am.M(4.33f));
        path.moveTo(-am.M(4.33f), am.M(4.33f));
        path.lineTo(am.M(4.33f), -am.M(4.33f));
        final byte b2 = 0;
        this.a = new gn0(cn0Var, this, 0, !xibVar.P.s0.c());
        setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(44.0f));
        ya yaVar = new ya(xibVar, activity, djc.t0, (uo7) new qkc() { // from class: uo7
            @Override // qkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                int i = 0;
                xib xibVar2 = xibVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rhc rhcVar = (rhc) obj2;
                        rhcVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < xibVar2.d.size(); i3++) {
                            Integer num = (Integer) xibVar2.d.get(i3);
                            int intValue = num.intValue();
                            kgb kgbVar = (kgb) xibVar2.c.get(intValue);
                            int i4 = xo7.b;
                            ggc L = ggc.L(xo7.class);
                            L.d = intValue;
                            L.H = kgbVar;
                            L.A = i2;
                            L.M(xibVar2.f == intValue);
                            L.f = xibVar2.e.contains(num);
                            L.E = new w0(xibVar2, intValue, (byte) 13);
                            arrayList.add(L);
                            if (xibVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        rhcVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        xibVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            xibVar2.d.add(Integer.valueOf(((ggc) obj3).d));
                        }
                        am.e0(xibVar2.b, new vn7(xibVar2, (byte) 1));
                        break;
                }
            }
        }, new cp6(xibVar, (byte) 16), e83Var);
        this.b = yaVar;
        yaVar.h3.r = false;
        yaVar.setClipToPadding(false);
        yaVar.setClipChildren(false);
        yaVar.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        addView(yaVar, b1f.e(-2, ru7.E1, 85));
        yaVar.G1(true);
        yaVar.L1(new qkc() { // from class: uo7
            @Override // qkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                int i = 0;
                xib xibVar2 = xibVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rhc rhcVar = (rhc) obj2;
                        rhcVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < xibVar2.d.size(); i3++) {
                            Integer num = (Integer) xibVar2.d.get(i3);
                            int intValue = num.intValue();
                            kgb kgbVar = (kgb) xibVar2.c.get(intValue);
                            int i4 = xo7.b;
                            ggc L = ggc.L(xo7.class);
                            L.d = intValue;
                            L.H = kgbVar;
                            L.A = i2;
                            L.M(xibVar2.f == intValue);
                            L.f = xibVar2.e.contains(num);
                            L.E = new w0(xibVar2, intValue, (byte) 13);
                            arrayList.add(L);
                            if (xibVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        rhcVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        xibVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            xibVar2.d.add(Integer.valueOf(((ggc) obj3).d));
                        }
                        am.e0(xibVar2.b, new vn7(xibVar2, (byte) 1));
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

    public abstract void a(gn0 gn0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        if (f2 < 1.0f) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((xib) this).P.s0.c();
        Paint paint = this.F;
        gn0 gn0Var = this.a;
        if (c) {
            a(gn0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = gn0Var.d();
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
            ya yaVar = this.b;
            yaVar.animate().cancel();
            if (z2) {
                yaVar.setVisibility(0);
                zr8.t(yaVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.65f).scaleY(z ? 1.0f : 0.65f).setListener(new ri4((byte) 16, this, z)).setUpdateListener(new ue6(this, (byte) 5)), r63.h, 360L);
            } else {
                yaVar.setVisibility(z ? 0 : 8);
                yaVar.setAlpha(z ? 1.0f : 0.0f);
                yaVar.setScaleX(z ? 1.0f : 0.65f);
                yaVar.setScaleY(z ? 1.0f : 0.65f);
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
        float width = getWidth() - am.M(42.0f);
        float height = getHeight() - am.M(34.0f);
        float width2 = getWidth() - am.M(12.0f);
        float height2 = getHeight() - am.M(4.0f);
        RectF rectF = this.r;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-am.M(8.0f), -am.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        float M = am.M(2.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(M);
        paint.setAlpha(ru7.d4);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - am.M(0.9f), paint);
        ysb ysbVar = this.x;
        ya yaVar = this.b;
        if (ysbVar != null) {
            ysbVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - am.M(0.6f), 1.0f - yaVar.getAlpha(), -1, canvas);
        }
        if (yaVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (yaVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.L != null) {
            float d = this.K.d(this.J);
            if (d > 0.0f) {
                float U1 = am.U1(0.6f, 1.0f, d);
                float j = this.L.j() + am.M(11.0f) + am.M(11.0f);
                float M2 = am.M(32.0f);
                float f = rectF.right - j;
                float M3 = (rectF.top - am.M(9.66f)) - M2;
                float f2 = rectF.right;
                float M4 = rectF.top - am.M(9.66f);
                RectF rectF3 = this.G;
                rectF3.set(f, M3, f2, M4);
                rectF3.set(rectF3.right - (rectF3.width() * U1), rectF3.bottom - (rectF3.height() * U1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - d) * am.M(4.0f));
                this.I.rewind();
                float M5 = am.M(8.0f);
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
                this.I.lineTo(rectF3.right - am.M(8.0f), rectF3.bottom);
                this.I.lineTo(rectF3.right - am.M(14.5f), rectF3.bottom + am.M(5.66f));
                this.I.lineTo(rectF3.right - am.M(21.0f), rectF3.bottom);
                float f9 = rectF3.left;
                float f10 = rectF3.bottom;
                rectF4.set(f9, f10 - M5, f9 + M5, f10);
                this.I.arcTo(rectF4, 90.0f, 90.0f, false);
                this.I.close();
                rectF3.bottom += am.M(5.66f);
                canvas.save();
                canvas.clipPath(this.I);
                b(canvas, rectF3, M5, d);
                canvas.restore();
                canvas.save();
                canvas.scale(U1, U1, rectF3.right, rectF3.bottom);
                this.L.c((rectF.right - j) + am.M(11.0f), (rectF.top - am.M(9.66f)) - (M2 / 2.0f), d, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ya yaVar = this.b;
        if (view != yaVar) {
            return super.drawChild(canvas, view, j);
        }
        float x = yaVar.getX();
        float y = yaVar.getY();
        float x2 = yaVar.getX() + yaVar.getWidth();
        float y2 = yaVar.getY() + yaVar.getHeight();
        RectF rectF = this.E;
        rectF.set(x, y, x2, y2);
        am.h3(rectF, yaVar.getScaleX(), yaVar.getPivotX() + yaVar.getX(), yaVar.getPivotY() + yaVar.getY());
        b(canvas, rectF, am.M(10.0f), yaVar.getAlpha());
        this.M.rewind();
        this.M.addRoundRect(rectF, am.M(10.0f), am.M(10.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.M);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ya yaVar = this.b;
        yaVar.setPivotX(yaVar.getWidth() - am.M(15.0f));
        yaVar.setPivotY(yaVar.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(176.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        e61 e61Var = this.n;
        if (action == 0) {
            e61Var.c(contains);
            if (this.N && !contains) {
                if (!this.E.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                e61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (e61Var.i) {
                d(!this.N, true);
            }
            e61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            e61Var.c(false);
        }
        return e61Var.i || super.onTouchEvent(motionEvent);
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        am.e0(this.b, new sr0(this, i, (byte) 2));
    }
}
