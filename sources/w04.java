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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w04 extends View {
    public final wie H;
    public w7f I;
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
    public final sn x;
    public final sn y;

    public w04(Context context, wie wieVar) {
        super(context);
        this.a = nm.M(nm.S1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        h63 h63Var = h63.h;
        this.x = new sn(125L, this, h63Var);
        this.y = new sn(125L, this, h63Var);
        this.J = -1;
        this.K = true;
        this.H = wieVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = aje.b5;
        wie wieVar = this.H;
        aje.B1(aje.u0(i, wieVar), this.c);
        aje.B1(aje.u0(i, wieVar), this.d);
        lt2.b.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.yf, wieVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        w04 w04Var = this;
        int measuredWidth = w04Var.getMeasuredWidth();
        int measuredHeight = w04Var.getMeasuredHeight() - nm.M(2.0f);
        Drawable drawable = w04Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = w04Var.h - nm.M(9.0f);
        int measuredHeight2 = w04Var.getMeasuredHeight() - nm.M(6.34f);
        int M2 = nm.M(9.0f) + w04Var.h;
        int measuredHeight3 = w04Var.getMeasuredHeight();
        Drawable drawable2 = w04Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (w04Var.e != null) {
            boolean z2 = w04Var.f;
            wie wieVar = w04Var.H;
            int[] iArr = w04Var.n;
            sn snVar = w04Var.x;
            Paint paint = w04Var.s;
            Drawable[] drawableArr = w04Var.b;
            RectF rectF = w04Var.w;
            float f = 1.0f;
            int i = w04Var.a;
            if (!z2) {
                float f2 = snVar.f(false, iArr[0]);
                float f3 = i;
                int M3 = nm.M(5.0f);
                float f4 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f3 * f2) + nm.M((f2 * 4.0f) + 5.0f)), f4, r4 + i, i2);
                rectF.inset(nm.M(-2.0f), nm.M(-2.0f));
                paint.setColor(aje.u0(aje.c6, wieVar));
                canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = nm.M((i3 << 2) + 5) + (i * i3);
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
                float f6 = (i4 == 0 ? snVar : w04Var.y).f(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -f6));
                rectF.set((int) ((i * (f6 + f)) + nm.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), nm.Y1(max, ((nm.M(f) + i) * i4) + nm.M(3.0f), (w04Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(nm.M(-2.0f), nm.M(max * (-2.0f)));
                paint.setColor(aje.q1(nm.V1(f, 0.5f, max), aje.u0(aje.c6, wieVar)));
                canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = nm.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((nm.M(f) + i) * i4) + nm.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                w04Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(nm.M(5.0f), (getMeasuredHeight() - i) / 2, nm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(nm.M(8.45f) + i, nm.M(2.0f), g59.v(8.45f, i, 1), getMeasuredHeight() - nm.M(6.0f), aje.h0);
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
            nm.c4(this);
            w7f w7fVar = this.I;
            if (w7fVar != null) {
                w7fVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(w7f w7fVar) {
        this.I = w7fVar;
    }
}
