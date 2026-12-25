// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vyc extends View {
    public final jp a;
    public final jp b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final io h;
    public final int[] n;

    public vyc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        k93 k93Var = k93.h;
        this.h = new io(this, 0L, 300L, k93Var);
        this.n = new int[]{v28.Z1, v28.P3, 360, 480, 720, 1080, 1440, 2160};
        jp jpVar = new jp(true, false, false);
        this.a = jpVar;
        jpVar.n(0.4f, 360L, k93Var);
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.u(-1);
        jpVar.w(cn.O(10.6f));
        jpVar.setCallback(this);
        jpVar.b = 17;
        jp jpVar2 = new jp(true, false, false);
        this.b = jpVar2;
        jpVar2.n(0.2f, 360L, k93Var);
        jpVar2.x(cn.r1("fonts/num.otf"));
        jpVar2.u(-1);
        jpVar2.w(cn.O(8.6f));
        jpVar2.setCallback(this);
        jpVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        jpVar2.a.setXfermode(new PorterDuffXfermode(mode));
        jpVar2.N = cn.q.x;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(mode));
    }

    public final void a(int i, boolean z, boolean z2) {
        this.f = !z || z2;
        jp jpVar = this.b;
        jp jpVar2 = this.a;
        if (z2) {
            jpVar2.t("GIF", true, true);
            jpVar.t("", true, true);
        } else {
            jpVar2.t(i >= 720 ? "HD" : "SD", true, true);
            int[] iArr = this.n;
            int length = iArr.length - 1;
            while (true) {
                if (length < 0) {
                    length = -1;
                    break;
                } else if (i >= iArr[length]) {
                    break;
                } else {
                    length--;
                }
            }
            if (length < 0) {
                jpVar.t("", true, true);
            } else if (length == 6) {
                jpVar.t("2K", TextUtils.isEmpty(jpVar.i), true);
            } else if (length == 7) {
                jpVar.t("4K", TextUtils.isEmpty(jpVar.i), true);
            } else {
                jpVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(jpVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v28.d4, 31);
        float B = bxb.B(this.h.e(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(cn.O(1.33f));
        float O = cn.O(21.33f);
        float O2 = cn.O(6.0f);
        jp jpVar = this.a;
        float max = Math.max(O, jpVar.c() + O2);
        float O3 = cn.O(17.33f);
        RectF rectF = cn.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, cn.O(4.0f), cn.O(4.0f), paint);
        Rect rect = cn.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        jpVar.setBounds(rect);
        jpVar.C = i;
        jpVar.draw(canvas);
        jp jpVar2 = this.b;
        rect.set((int) ((cn.O(16.0f) + (getWidth() / 2.0f)) - (jpVar2.c() + (cn.O(2.0f) * jpVar2.i()))), (int) ((getHeight() / 2.0f) - cn.O(14.0f)), (int) (cn.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - cn.O(14.0f)) + cn.O(8.33f)));
        rectF.set(rect);
        rectF.inset(-cn.O(1.33f), -cn.O(1.33f));
        canvas.drawRoundRect(rectF, cn.O(1.66f), cn.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v28.d4, 31);
        rectF.set(rect);
        int i2 = (int) (jpVar2.i() * B);
        Paint paint2 = this.d;
        paint2.setAlpha(i2);
        canvas.drawRoundRect(rectF, cn.O(1.66f), cn.O(1.66f), paint2);
        rect.offset((int) (-cn.O(1.33f)), 0);
        canvas.save();
        jpVar2.setBounds(rect);
        jpVar2.draw(canvas);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    public void setPhotoState(boolean z) {
        this.f = false;
        this.a.t(z ? "HD" : "SD", true, true);
        this.b.t("", false, true);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.a == drawable || this.b == drawable || super.verifyDrawable(drawable);
    }
}
