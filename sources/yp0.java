// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final ayb c;
    public final yha d;
    public final vub e;
    public final vub f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public yp0(Context context, int i, ayb aybVar, yha yhaVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = aybVar;
        this.d = yhaVar;
        vub vubVar = new vub(ii6.M0(2131753055, null), 14.0f, bm.o());
        this.e = vubVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vubVar.a();
        vub vubVar2 = new vub("", 13.0f, null);
        this.f = vubVar2;
        vubVar2.l(4);
        vubVar2.a();
        this.g = context.getResources().getDrawable(R.drawable.filled_topic_new_24).mutate();
        Drawable e = o40.e(context, R.drawable.arrow_more);
        this.h = e;
        e.setAlpha(sv7.i2);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        ayb aybVar = this.c;
        if (eyb.g1(aybVar)) {
            int u0 = eyb.u0(eyb.za, aybVar);
            i = eyb.u0(eyb.Aa, aybVar);
            i2 = u0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.l;
        Drawable drawable = this.h;
        Drawable drawable2 = this.g;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.l = i;
            int i4 = this.l;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.l, mode));
        }
        float M = bm.M(16.0f);
        float M2 = bm.M(16.0f);
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, M, M2, b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + bm.M(17.0f));
        canvas.drawCircle(rectF.centerX(), bm.M(35.0f), bm.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - bm.M(20.0f));
        int M3 = bm.M(15.0f);
        drawable2.setBounds(centerX, M3, bm.M(40.0f) + centerX, bm.M(40.0f) + M3);
        drawable2.draw(canvas);
        canvas.translate(0.0f, bm.M(70.0f));
        canvas.translate(0.0f, bm.M(14.0f));
        float centerX2 = rectF.centerX();
        vub vubVar = this.e;
        this.e.c(centerX2 - (vubVar.j() / 2.0f), vubVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, vubVar.h());
        canvas.translate(0.0f, bm.M(4.0f));
        float centerX3 = rectF.centerX();
        vub vubVar2 = this.f;
        this.f.c(centerX3 - (vubVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, vubVar2.h());
        canvas.translate(0.0f, bm.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - bm.M(10.0f)), 0, (int) (rectF.centerX() + bm.M(10.0f)), bm.M(20.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
