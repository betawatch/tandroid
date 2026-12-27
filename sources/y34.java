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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y34 extends View {
    public final bqd H;
    public xfe I;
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
    public final go x;
    public final go y;

    public y34(Context context, bqd bqdVar) {
        super(context);
        this.a = an.M(an.S1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        c93 c93Var = c93.h;
        this.x = new go(125L, this, c93Var);
        this.y = new go(125L, this, c93Var);
        this.J = -1;
        this.K = true;
        this.H = bqdVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = fqd.b5;
        bqd bqdVar = this.H;
        fqd.B1(fqd.u0(i, bqdVar), this.c);
        fqd.B1(fqd.u0(i, bqdVar), this.d);
        zv2.b.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.yf, bqdVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y34 y34Var = this;
        int measuredWidth = y34Var.getMeasuredWidth();
        int measuredHeight = y34Var.getMeasuredHeight() - an.M(2.0f);
        Drawable drawable = y34Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = y34Var.h - an.M(9.0f);
        int measuredHeight2 = y34Var.getMeasuredHeight() - an.M(6.34f);
        int M2 = an.M(9.0f) + y34Var.h;
        int measuredHeight3 = y34Var.getMeasuredHeight();
        Drawable drawable2 = y34Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (y34Var.e != null) {
            boolean z2 = y34Var.f;
            bqd bqdVar = y34Var.H;
            int[] iArr = y34Var.n;
            go goVar = y34Var.x;
            Paint paint = y34Var.s;
            Drawable[] drawableArr = y34Var.b;
            RectF rectF = y34Var.w;
            float f = 1.0f;
            int i = y34Var.a;
            if (!z2) {
                float f2 = goVar.f(false, iArr[0]);
                float f3 = i;
                int M3 = an.M(5.0f);
                float f4 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f3 * f2) + an.M((f2 * 4.0f) + 5.0f)), f4, r4 + i, i2);
                rectF.inset(an.M(-2.0f), an.M(-2.0f));
                paint.setColor(fqd.u0(fqd.c6, bqdVar));
                canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = an.M((i3 << 2) + 5) + (i * i3);
                        float min = ((1.0f - (Math.min(0.5f, Math.abs(i3 - f2)) * 2.0f)) * 0.1f) + 0.9f;
                        canvas.save();
                        float f5 = f3 / 2.0f;
                        canvas.scale(min, min, M4 + f5, f5 + f4);
                        drawable3.setBounds(M4, M3, M4 + i, i2);
                        drawable3.draw(canvas);
                        canvas.restore();
                    }
                }
                return;
            }
            int i4 = 0;
            while (i4 < 2) {
                float f6 = (i4 == 0 ? goVar : y34Var.y).f(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -f6));
                rectF.set((int) ((i * (f6 + f)) + an.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), an.Y1(max, ((an.M(f) + i) * i4) + an.M(3.0f), (y34Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(an.M(-2.0f), an.M(max * (-2.0f)));
                paint.setColor(fqd.q1(an.V1(f, 0.5f, max), fqd.u0(fqd.c6, bqdVar)));
                canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = an.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((an.M(f) + i) * i4) + an.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                y34Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(an.M(5.0f), (getMeasuredHeight() - i) / 2, an.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(an.M(8.45f) + i, an.M(2.0f), dd9.v(8.45f, i, 1), getMeasuredHeight() - an.M(6.0f), fqd.h0);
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
            an.c4(this);
            xfe xfeVar = this.I;
            if (xfeVar != null) {
                xfeVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(xfe xfeVar) {
        this.I = xfeVar;
    }
}
