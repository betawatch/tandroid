// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w24 extends View {
    public final f6c H;
    public rvc I;
    public int J;
    public boolean K;
    public long L;
    public boolean M;
    public final int a;
    public final Drawable[] b;
    public final Drawable c;
    public final Drawable d;
    public String e;
    public boolean f;
    public int h;
    public final int[] n;
    public final int[] r;
    public final Paint s;
    public final RectF w;
    public final hn x;
    public final hn y;

    public w24(Context context, f6c f6cVar) {
        super(context);
        this.a = cm.M(cm.R1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        i83 i83Var = i83.h;
        this.x = new hn(125L, this, i83Var);
        this.y = new hn(125L, this, i83Var);
        this.J = -1;
        this.K = true;
        this.H = f6cVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = j6c.b5;
        f6c f6cVar = this.H;
        j6c.A1(j6c.u0(i, f6cVar), this.c);
        j6c.A1(j6c.u0(i, f6cVar), this.d);
        fv2.b.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.yf, f6cVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        w24 w24Var = this;
        int measuredWidth = w24Var.getMeasuredWidth();
        int measuredHeight = w24Var.getMeasuredHeight() - cm.M(2.0f);
        Drawable drawable = w24Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = w24Var.h - cm.M(9.0f);
        int measuredHeight2 = w24Var.getMeasuredHeight() - cm.M(6.34f);
        int M2 = cm.M(9.0f) + w24Var.h;
        int measuredHeight3 = w24Var.getMeasuredHeight();
        Drawable drawable2 = w24Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (w24Var.e != null) {
            boolean z2 = w24Var.f;
            f6c f6cVar = w24Var.H;
            int[] iArr = w24Var.n;
            hn hnVar = w24Var.x;
            Paint paint = w24Var.s;
            Drawable[] drawableArr = w24Var.b;
            RectF rectF = w24Var.w;
            float f = 1.0f;
            int i = w24Var.a;
            if (!z2) {
                float e = hnVar.e(false, iArr[0]);
                float f2 = i;
                int M3 = cm.M(5.0f);
                float f3 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f2 * e) + cm.M((e * 4.0f) + 5.0f)), f3, r4 + i, i2);
                rectF.inset(cm.M(-2.0f), cm.M(-2.0f));
                paint.setColor(j6c.u0(j6c.c6, f6cVar));
                canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = cm.M((i3 << 2) + 5) + (i * i3);
                        float min = ((1.0f - (Math.min(0.5f, Math.abs(i3 - e)) * 2.0f)) * 0.1f) + 0.9f;
                        canvas.save();
                        float f4 = f2 / 2.0f;
                        canvas.scale(min, min, M4 + f4, f4 + f3);
                        drawable3.setBounds(M4, M3, M4 + i, i2);
                        drawable3.draw(canvas);
                        canvas.restore();
                    }
                }
                return;
            }
            int i4 = 0;
            while (i4 < 2) {
                float e2 = (i4 == 0 ? hnVar : w24Var.y).e(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -e2));
                rectF.set((int) ((i * (e2 + f)) + cm.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), cm.X1(max, ((cm.M(f) + i) * i4) + cm.M(3.0f), (w24Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(cm.M(-2.0f), cm.M(max * (-2.0f)));
                paint.setColor(j6c.p1(cm.U1(f, 0.5f, max), j6c.u0(j6c.c6, f6cVar)));
                canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = cm.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((cm.M(f) + i) * i4) + cm.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                w24Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(cm.M(5.0f), (getMeasuredHeight() - i) / 2, cm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(cm.M(8.45f) + i, cm.M(2.0f), le9.w(8.45f, i, 1), getMeasuredHeight() - cm.M(6.0f), j6c.h0);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.M) {
            this.M = false;
            return false;
        }
        if (!this.f) {
            return super.onTouchEvent(motionEvent);
        }
        int i4 = 0;
        while (true) {
            Drawable[] drawableArr = this.b;
            if (i4 >= drawableArr.length) {
                i4 = -1;
                break;
            }
            if (drawableArr[i4].getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) || ((i3 = this.J) != -1 && ((i4 == 0 || ((i3 == 0 && i4 >= 1 && i4 <= 5) || (i3 == 1 && i4 >= 6 && i4 <= 10))) && ((int) motionEvent.getX()) >= drawableArr[i4].getBounds().left && ((int) motionEvent.getX()) <= drawableArr[i4].getBounds().right))) {
                break;
            }
            i4++;
        }
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2 && motionEvent.getAction() != 1) {
            return false;
        }
        int action = motionEvent.getAction();
        int[] iArr = this.n;
        if (action == 0) {
            this.J = -1;
            this.L = System.currentTimeMillis();
            this.K = iArr[0] == iArr[1];
        }
        int i5 = iArr[0];
        int[] iArr2 = this.r;
        iArr2[0] = i5;
        iArr2[1] = iArr[1];
        boolean z = System.currentTimeMillis() - this.L > 300 && motionEvent.getAction() == 2;
        if (i4 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
        } else if (i4 >= 1 && i4 <= 5 && ((i2 = this.J) == -1 || i2 == 0)) {
            this.J = 0;
            int i6 = i4 - 1;
            iArr[0] = i6;
            if (iArr[1] == -1 || (this.K && z)) {
                iArr[1] = i6;
            }
        } else if (i4 >= 6 && i4 <= 10 && ((i = this.J) == -1 || i == 1)) {
            this.J = 1;
            int i7 = i4 - 6;
            iArr[1] = i7;
            if (iArr[0] == -1 || (this.K && z)) {
                iArr[0] = i7;
            }
        }
        if (iArr2[0] != iArr[0] || iArr2[1] != iArr[1]) {
            cm.Z3(this);
            rvc rvcVar = this.I;
            if (rvcVar != null) {
                rvcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
            }
        }
        invalidate();
        if (motionEvent.getAction() == 1) {
            this.J = -1;
        }
        return true;
    }

    public void setArrowX(int i) {
        this.h = i;
        invalidate();
    }

    public void setOnSelectionUpdateListener(rvc rvcVar) {
        this.I = rvcVar;
    }
}
