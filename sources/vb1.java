// default package

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vb1 {
    public static final int[] p = {R.attr.state_enabled, R.attr.state_pressed};
    public rw2 a;
    public final ArrayList b = new ArrayList();
    public int c;
    public boolean d;
    public final km9 e;
    public final View f;
    public final Paint g;
    public Runnable h;
    public boolean i;
    public Runnable j;
    public final o1 k;
    public boolean l;
    public final CornerPathEffect m;
    public boolean n;
    public final Paint o;

    public vb1(View view) {
        Paint paint = new Paint(1);
        this.g = paint;
        this.k = new o1(this, (byte) 14);
        float M = pm.M(12.0f);
        this.f = view;
        CornerPathEffect cornerPathEffect = new CornerPathEffect(M);
        this.m = cornerPathEffect;
        paint.setPathEffect(cornerPathEffect);
        Paint paint2 = new Paint(1);
        this.o = paint2;
        paint2.setFilterBitmap(true);
        paint2.setPathEffect(new CornerPathEffect(pm.M(12.0f)));
        paint2.setColor(-1);
        Paint paint3 = new Paint(1);
        paint3.setFilterBitmap(true);
        paint3.setColor(-1);
        km9 km9Var = new km9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{eve.v0(null, eve.c6, false) & 436207615}), null, new ub1(this, paint3, (byte) 0));
        this.e = km9Var;
        km9Var.setCallback(view);
    }

    public final void a(RectF rectF) {
        int i = this.c + 1;
        this.c = i;
        ArrayList arrayList = this.b;
        if (i > arrayList.size()) {
            arrayList.add(new RectF());
        }
        ((RectF) arrayList.get(this.c - 1)).set(rectF);
    }

    public final boolean b(MotionEvent motionEvent) {
        Runnable runnable;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        View view = this.f;
        o1 o1Var = this.k;
        km9 km9Var = this.e;
        if (action == 0) {
            for (int i = 0; i < this.c; i++) {
                float f = x;
                float f2 = y;
                if (((RectF) this.b.get(i)).contains(f, f2)) {
                    this.d = true;
                    if (km9Var != null) {
                        km9Var.setHotspot(f, f2);
                        km9Var.setState(p);
                    }
                    pm.r(o1Var);
                    if (this.l) {
                        pm.i3(o1Var, ViewConfiguration.getLongPressTimeout());
                    }
                    view.invalidate();
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.d) {
                if (motionEvent.getAction() == 1 && (runnable = this.h) != null) {
                    runnable.run();
                }
                view.playSoundEffect(0);
                if (km9Var != null) {
                    km9Var.setState(StateSet.NOTHING);
                }
                this.d = false;
                view.invalidate();
            }
            pm.r(o1Var);
        } else if (motionEvent.getAction() == 2 && this.d && km9Var != null) {
            km9Var.setHotspot(x, y);
        }
        return this.d;
    }

    public final void c(Canvas canvas, Paint paint) {
        int i = this.c;
        CornerPathEffect cornerPathEffect = this.m;
        km9 km9Var = this.e;
        int i2 = 0;
        ArrayList arrayList = this.b;
        if (i <= 1) {
            if (i == 1) {
                if (km9Var != null) {
                    km9Var.setBounds((int) ((RectF) arrayList.get(0)).left, (int) ((RectF) arrayList.get(0)).top, (int) ((RectF) arrayList.get(0)).right, (int) ((RectF) arrayList.get(0)).bottom);
                }
                if (!this.n) {
                    paint.setPathEffect(cornerPathEffect);
                    canvas.drawRoundRect((RectF) arrayList.get(0), 0.0f, 0.0f, paint);
                    return;
                } else {
                    paint.setPathEffect(null);
                    float min = Math.min(((RectF) arrayList.get(0)).width(), ((RectF) arrayList.get(0)).height()) / 2.0f;
                    canvas.drawRoundRect((RectF) arrayList.get(0), min, min, paint);
                    return;
                }
            }
            return;
        }
        if (!this.i) {
            rw2 rw2Var = this.a;
            if (rw2Var == null) {
                this.a = new rw2(2);
            } else {
                rw2Var.rewind();
            }
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int i7 = this.c;
                if (i2 >= i7) {
                    break;
                }
                int i8 = i2 + 1;
                if (i8 < i7) {
                    float f = ((RectF) arrayList.get(i2)).right;
                    float f2 = ((RectF) arrayList.get(i8)).right;
                    if (Math.abs(f - f2) < pm.M(4.0f)) {
                        RectF rectF = (RectF) arrayList.get(i8);
                        RectF rectF2 = (RectF) arrayList.get(i2);
                        float max = Math.max(f, f2);
                        rectF2.right = max;
                        rectF.right = max;
                    }
                }
                if (i2 == 0 || ((RectF) arrayList.get(i2)).bottom > i3) {
                    i3 = (int) ((RectF) arrayList.get(i2)).bottom;
                }
                if (i2 == 0 || ((RectF) arrayList.get(i2)).right > i4) {
                    i4 = (int) ((RectF) arrayList.get(i2)).right;
                }
                if (i2 == 0 || ((RectF) arrayList.get(i2)).left < i5) {
                    i5 = (int) ((RectF) arrayList.get(i2)).left;
                }
                if (i2 == 0 || ((RectF) arrayList.get(i2)).top < i6) {
                    i6 = (int) ((RectF) arrayList.get(i2)).top;
                }
                this.a.addRect((RectF) arrayList.get(i2), Path.Direction.CCW);
                if (km9Var != null) {
                    km9Var.setBounds(i5, i6, i4, i3);
                }
                i2 = i8;
            }
            this.a.a();
            this.i = true;
        }
        paint.setPathEffect(cornerPathEffect);
        rw2 rw2Var2 = this.a;
        if (rw2Var2 != null) {
            canvas.drawPath(rw2Var2, paint);
        }
    }
}
