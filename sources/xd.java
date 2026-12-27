// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xd extends View implements hrd {
    public final ImageReceiver a;
    public final String b;
    public final String c;
    public final TextPaint d;
    public StaticLayout e;
    public float f;
    public float h;
    public final TextPaint n;
    public StaticLayout r;
    public float s;
    public float w;
    public final krd x;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xd(Context context, t17 t17Var, String str, int i, krd krdVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.n = textPaint2;
        this.x = krdVar;
        setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        setBackground(ord.L0(false));
        setMinimumWidth(an.M(196.0f));
        setLayoutParams(new LinearLayout.LayoutParams(-1, 48));
        int i2 = ord.y8;
        textPaint.setColor(ord.u0(i2, krdVar));
        textPaint.setTextSize(an.M(16.0f));
        textPaint2.setColor(ord.u0(i2, krdVar));
        textPaint2.setAlpha(e38.m1);
        textPaint2.setTextSize(an.M(13.0f));
        String valueOf = String.valueOf(str);
        this.b = valueOf;
        this.c = String.valueOf(i);
        imageReceiver.p0(an.M(4.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, PorterDuff.Mode.MULTIPLY));
        kr2 kr2Var = new kr2(ord.Z(an.M(6.0f), -13750737), mutate);
        kr2Var.x = false;
        int M = an.M(18.0f);
        int M2 = an.M(18.0f);
        kr2Var.e = M;
        kr2Var.f = M2;
        if (t17Var != null) {
            String str2 = t17Var.c;
            if (str2 != null) {
                imageReceiver.Z(oz5.g(str2), "30.0_30.0", null, null, kr2Var, null, 0);
            } else if (t17Var.I != null) {
                boolean z = t17Var.b;
                int i3 = t17Var.C;
                if (z) {
                    StringBuilder l = ayb.l(i3, "vthumb://", ":");
                    l.append(t17Var.I);
                    imageReceiver.Z(oz5.g(l.toString()), "30.0_30.0", null, null, kr2Var, null, 0);
                } else {
                    StringBuilder l2 = ayb.l(i3, "thumb://", ":");
                    l2.append(t17Var.I);
                    imageReceiver.Z(oz5.g(l2.toString()), "30.0_30.0", null, null, kr2Var, null, 0);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) valueOf);
            sb.append(i <= 0 ? " ".concat(qo6.H(',', "Media", i)) : "");
            setContentDescription(sb.toString());
        }
        imageReceiver.f0(kr2Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) valueOf);
        sb2.append(i <= 0 ? " ".concat(qo6.H(',', "Media", i)) : "");
        setContentDescription(sb2.toString());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft();
        float M = an.M(30.0f);
        float M2 = an.M(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(paddingLeft, (getMeasuredHeight() - an.M(30.0f)) / 2.0f, M, M2);
        imageReceiver.g(canvas);
        float M3 = paddingLeft + an.M(30.0f) + an.M(12.0f);
        if (this.e != null) {
            canvas.save();
            canvas.translate(M3 - this.h, (getMeasuredHeight() - this.e.getHeight()) / 2.0f);
            this.e.draw(canvas);
            M3 = M3 + this.f + an.M(6.0f);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate(M3 - this.w, an.O(1.6f) + ((getMeasuredHeight() - this.r.getHeight()) / 2.0f));
            this.r.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (((View.MeasureSpec.getSize(i) - an.M(30.0f)) - an.M(12.0f)) - getPaddingLeft()) - getPaddingRight();
        StaticLayout staticLayout = this.e;
        if (staticLayout == null || staticLayout.getWidth() != size) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            String str = this.b;
            TextPaint textPaint = this.d;
            CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, size, truncateAt);
            int max = Math.max(0, size);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout2 = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
            this.e = staticLayout2;
            this.h = staticLayout2.getLineCount() > 0 ? this.e.getLineLeft(0) : 0.0f;
            float lineWidth = this.e.getLineCount() > 0 ? this.e.getLineWidth(0) : 0.0f;
            this.f = lineWidth;
            int M = size - ((int) (lineWidth + an.M(8.0f)));
            TextPaint textPaint2 = this.n;
            StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(this.c, textPaint2, M, truncateAt), textPaint2, Math.max(0, M), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.w = staticLayout3.getLineCount() > 0 ? this.r.getLineLeft(0) : 0.0f;
            this.s = this.r.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension((int) Math.min(an.M(12.0f) + an.M(30.0f) + getPaddingLeft() + this.f + an.M(8.0f) + this.s + getPaddingRight(), View.MeasureSpec.getSize(i)), an.M(48.0f));
        } else if (View.MeasureSpec.getMode(i) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(48.0f));
        }
    }

    @Override // hrd
    public final void updateColors() {
        TextPaint textPaint = this.n;
        try {
            int u0 = ord.u0(ord.y8, this.x);
            this.d.setColor(u0);
            textPaint.setColor(u0);
            textPaint.setAlpha(e38.m1);
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
