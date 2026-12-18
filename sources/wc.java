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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wc extends View implements c6c {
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
    public final f6c x;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wc(Context context, p07 p07Var, String str, int i, f6c f6cVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.n = textPaint2;
        this.x = f6cVar;
        setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        setBackground(j6c.K0(false));
        setMinimumWidth(cm.M(196.0f));
        setLayoutParams(new LinearLayout.LayoutParams(-1, 48));
        int i2 = j6c.y8;
        textPaint.setColor(j6c.u0(i2, f6cVar));
        textPaint.setTextSize(cm.M(16.0f));
        textPaint2.setColor(j6c.u0(i2, f6cVar));
        textPaint2.setAlpha(v18.m1);
        textPaint2.setTextSize(cm.M(13.0f));
        String valueOf = String.valueOf(str);
        this.b = valueOf;
        this.c = String.valueOf(i);
        imageReceiver.p0(cm.M(4.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, PorterDuff.Mode.MULTIPLY));
        pq2 pq2Var = new pq2(j6c.Y(cm.M(6.0f), -13750737), mutate);
        pq2Var.x = false;
        int M = cm.M(18.0f);
        int M2 = cm.M(18.0f);
        pq2Var.e = M;
        pq2Var.f = M2;
        if (p07Var != null) {
            String str2 = p07Var.c;
            if (str2 != null) {
                imageReceiver.Z(qy5.g(str2), "30.0_30.0", null, null, pq2Var, null, 0);
            } else if (p07Var.I != null) {
                boolean z = p07Var.b;
                int i3 = p07Var.C;
                if (z) {
                    StringBuilder m = le9.m(i3, "vthumb://", ":");
                    m.append(p07Var.I);
                    imageReceiver.Z(qy5.g(m.toString()), "30.0_30.0", null, null, pq2Var, null, 0);
                } else {
                    StringBuilder m2 = le9.m(i3, "thumb://", ":");
                    m2.append(p07Var.I);
                    imageReceiver.Z(qy5.g(m2.toString()), "30.0_30.0", null, null, pq2Var, null, 0);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) valueOf);
            sb.append(i <= 0 ? " ".concat(on6.H(',', "Media", i)) : "");
            setContentDescription(sb.toString());
        }
        imageReceiver.f0(pq2Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) valueOf);
        sb2.append(i <= 0 ? " ".concat(on6.H(',', "Media", i)) : "");
        setContentDescription(sb2.toString());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft();
        float M = cm.M(30.0f);
        float M2 = cm.M(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(paddingLeft, (getMeasuredHeight() - cm.M(30.0f)) / 2.0f, M, M2);
        imageReceiver.g(canvas);
        float M3 = paddingLeft + cm.M(30.0f) + cm.M(12.0f);
        if (this.e != null) {
            canvas.save();
            canvas.translate(M3 - this.h, (getMeasuredHeight() - this.e.getHeight()) / 2.0f);
            this.e.draw(canvas);
            M3 = M3 + this.f + cm.M(6.0f);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate(M3 - this.w, cm.O(1.6f) + ((getMeasuredHeight() - this.r.getHeight()) / 2.0f));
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
        int size = (((View.MeasureSpec.getSize(i) - cm.M(30.0f)) - cm.M(12.0f)) - getPaddingLeft()) - getPaddingRight();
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
            int M = size - ((int) (lineWidth + cm.M(8.0f)));
            TextPaint textPaint2 = this.n;
            StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(this.c, textPaint2, M, truncateAt), textPaint2, Math.max(0, M), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.w = staticLayout3.getLineCount() > 0 ? this.r.getLineLeft(0) : 0.0f;
            this.s = this.r.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension((int) Math.min(cm.M(12.0f) + cm.M(30.0f) + getPaddingLeft() + this.f + cm.M(8.0f) + this.s + getPaddingRight(), View.MeasureSpec.getSize(i)), cm.M(48.0f));
        } else if (View.MeasureSpec.getMode(i) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(48.0f));
        }
    }

    @Override // c6c
    public final void updateColors() {
        TextPaint textPaint = this.n;
        try {
            int u0 = j6c.u0(j6c.y8, this.x);
            this.d.setColor(u0);
            textPaint.setColor(u0);
            textPaint.setAlpha(v18.m1);
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
