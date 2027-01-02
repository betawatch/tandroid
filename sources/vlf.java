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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vlf extends View {
    public final wo a;
    public final wo b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final un h;
    public final int[] n;

    public vlf(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        q33 q33Var = q33.h;
        this.h = new un(this, 0L, 300L, q33Var);
        this.n = new int[]{jq7.Z1, 240, 360, 480, 720, 1080, 1440, 2160};
        wo woVar = new wo(true, false, false);
        this.a = woVar;
        woVar.n(0.4f, 360L, q33Var);
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.u(-1);
        woVar.w(pm.O(10.6f));
        woVar.setCallback(this);
        woVar.b = 17;
        wo woVar2 = new wo(true, false, false);
        this.b = woVar2;
        woVar2.n(0.2f, 360L, q33Var);
        woVar2.x(pm.r1("fonts/num.otf"));
        woVar2.u(-1);
        woVar2.w(pm.O(8.6f));
        woVar2.setCallback(this);
        woVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        woVar2.a.setXfermode(new PorterDuffXfermode(mode));
        woVar2.N = pm.q.x;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(mode));
    }

    public final void a(int i, boolean z, boolean z2) {
        this.f = !z || z2;
        wo woVar = this.b;
        wo woVar2 = this.a;
        if (z2) {
            woVar2.t("GIF", true, true);
            woVar.t("", true, true);
        } else {
            woVar2.t(i >= 720 ? "HD" : "SD", true, true);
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
                woVar.t("", true, true);
            } else if (length == 6) {
                woVar.t("2K", TextUtils.isEmpty(woVar.i), true);
            } else if (length == 7) {
                woVar.t("4K", TextUtils.isEmpty(woVar.i), true);
            } else {
                woVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(woVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
        float A = dja.A(this.h.e(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) A;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(pm.O(1.33f));
        float O = pm.O(21.33f);
        float O2 = pm.O(6.0f);
        wo woVar = this.a;
        float max = Math.max(O, woVar.c() + O2);
        float O3 = pm.O(17.33f);
        RectF rectF = pm.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, pm.O(4.0f), pm.O(4.0f), paint);
        Rect rect = pm.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        woVar.setBounds(rect);
        woVar.C = i;
        woVar.draw(canvas);
        wo woVar2 = this.b;
        rect.set((int) ((pm.O(16.0f) + (getWidth() / 2.0f)) - (woVar2.c() + (pm.O(2.0f) * woVar2.i()))), (int) ((getHeight() / 2.0f) - pm.O(14.0f)), (int) (pm.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - pm.O(14.0f)) + pm.O(8.33f)));
        rectF.set(rect);
        rectF.inset(-pm.O(1.33f), -pm.O(1.33f));
        canvas.drawRoundRect(rectF, pm.O(1.66f), pm.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
        rectF.set(rect);
        int i2 = (int) (woVar2.i() * A);
        Paint paint2 = this.d;
        paint2.setAlpha(i2);
        canvas.drawRoundRect(rectF, pm.O(1.66f), pm.O(1.66f), paint2);
        rect.offset((int) (-pm.O(1.33f)), 0);
        canvas.save();
        woVar2.setBounds(rect);
        woVar2.draw(canvas);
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
