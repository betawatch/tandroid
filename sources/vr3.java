// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vr3 extends View implements kr7, xsb {
    public boolean E;
    public int F;
    public final Paint a;
    public final Paint b;
    public final int c;
    public final ArrayList d;
    public float e;
    public float f;
    public float h;
    public final ImageReceiver n;
    public final ImageReceiver r;
    public final t69 s;
    public final t69 w;
    public boolean x;
    public int y;

    public vr3(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.d = new ArrayList();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.r = imageReceiver2;
        this.c = i;
        imageReceiver.y = true;
        imageReceiver2.y = true;
        t69 t69Var = new t69(R.raw.download_progress, gl.M(28.0f), gl.M(28.0f), true, null);
        this.s = t69Var;
        t69 t69Var2 = new t69(R.raw.download_finish, gl.M(28.0f), gl.M(28.0f), true, null);
        this.w = t69Var2;
        imageReceiver.g0(t69Var);
        imageReceiver2.g0(t69Var2);
        imageReceiver.M(1);
        t69Var.F(1);
        t69Var.start();
    }

    public final void a() {
        ArrayList arrayList;
        int i = this.c;
        ArrayList arrayList2 = sr3.q(i).H;
        HashMap hashMap = new HashMap();
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            hashMap.put(((ur3) arrayList.get(i2)).c, (ur3) arrayList.get(i2));
            sr3.q(i).v((qr3) arrayList.get(i2));
            i2++;
        }
        arrayList.clear();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String S0 = ((z77) arrayList2.get(i3)).S0();
            if (ud4.H(i).U(S0)) {
                ur3 ur3Var = (ur3) hashMap.get(S0);
                if (ur3Var == null) {
                    ur3Var = new ur3(this, S0);
                }
                sr3.q(i).a(S0, null, ur3Var);
                arrayList.add(ur3Var);
            }
        }
        if (arrayList.size() != 0 || this.E) {
            return;
        }
        if (sr3.q(i).J.size() > 0) {
            this.e = 1.0f;
            this.f = 1.0f;
            this.x = true;
        } else {
            this.e = 0.0f;
            this.f = 0.0f;
            this.x = false;
        }
    }

    public final void b() {
        float f;
        vi7.a0(this.c);
        int i = 0;
        long j = 0;
        long j2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            j += ((ur3) arrayList.get(i)).a;
            j2 += ((ur3) arrayList.get(i)).b;
            i++;
        }
        float f2 = 1.0f;
        if (j == 0) {
            this.e = 1.0f;
            f = 1.0f;
        } else {
            f = j2 / j;
            this.e = f;
        }
        if (f > 1.0f) {
            this.e = 1.0f;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
                this.e = 0.0f;
            } else {
                f2 = f;
            }
        }
        this.h = ((f2 - this.f) * 16.0f) / 150.0f;
        invalidate();
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.e5) {
            a();
            b();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        or7.f(this.c).b(this, or7.e5);
        this.n.I();
        this.r.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i2 = this.c;
            if (i >= size) {
                arrayList.clear();
                or7.f(i2).n(this, or7.e5);
                this.n.K();
                this.r.K();
                return;
            }
            sr3.q(i2).v((qr3) arrayList.get(i));
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getAlpha() != 0.0f) {
            int i = this.y;
            int i2 = etb.v8;
            int w0 = etb.w0(null, i2, false);
            ImageReceiver imageReceiver = this.r;
            ImageReceiver imageReceiver2 = this.n;
            Paint paint = this.a;
            Paint paint2 = this.b;
            if (i != w0) {
                this.y = etb.w0(null, i2, false);
                paint.setColor(etb.w0(null, i2, false));
                paint2.setColor(etb.w0(null, i2, false));
                int w02 = etb.w0(null, i2, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageReceiver2.p1 = new PorterDuffColorFilter(w02, mode);
                imageReceiver.p1 = new PorterDuffColorFilter(etb.w0(null, i2, false), mode);
                paint2.setAlpha(100);
            }
            float f = this.f;
            float f2 = this.e;
            if (f != f2) {
                float f3 = this.h;
                float f4 = f + f3;
                this.f = f4;
                if (f3 > 0.0f && f4 > f2) {
                    this.f = f2;
                } else if (f3 >= 0.0f || f4 >= f2) {
                    invalidate();
                } else {
                    this.f = f2;
                }
            }
            int M = gl.M(8.0f) + (getMeasuredHeight() / 2);
            float M2 = gl.M(1.0f);
            float M3 = gl.M(16.0f);
            RectF rectF = gl.P;
            float f5 = M;
            float f6 = f5 - M2;
            float f7 = f5 + M2;
            rectF.set(M3, f6, getMeasuredWidth() - M3, f7);
            canvas.drawRoundRect(rectF, M2, M2, paint2);
            rectF.set(M3, f6, ((getMeasuredWidth() - (2.0f * M3)) * this.f) + M3, f7);
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), f6);
            if (this.e != 1.0f) {
                this.x = false;
            }
            if (this.x) {
                imageReceiver.h(canvas, null);
            } else {
                imageReceiver2.h(canvas, null);
            }
            if (this.e == 1.0f && !this.x && this.s.b0 == 0) {
                t69 t69Var = this.w;
                t69Var.I(0, false, false);
                t69Var.start();
                this.x = true;
            }
            canvas.restore();
            if (getAlpha() != 0.0f) {
                this.E = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
        int M = gl.M(15.0f);
        float f = M;
        int i3 = M << 1;
        this.n.i0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
        this.r.i0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (f == 0.0f) {
            this.E = false;
        }
        super.setAlpha(f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != 0) {
            this.E = false;
        }
        super.setVisibility(i);
    }

    @Override // xsb
    public final void updateColors() {
        t69 t69Var;
        t69 t69Var2 = this.s;
        if (t69Var2 == null || (t69Var = this.w) == null) {
            return;
        }
        int w0 = etb.w0(null, etb.v8, false);
        if (w0 != this.F || t69Var2.getColorFilter() == null) {
            this.F = w0;
            t69Var2.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            t69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC));
            invalidate();
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
