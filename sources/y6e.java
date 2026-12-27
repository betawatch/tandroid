// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y6e extends FrameLayout implements ypd {
    public final bqd a;
    public boolean b;
    public final v6e c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final w6e f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final go s;

    public y6e(Context context, bqd bqdVar) {
        super(context);
        this.r = -1;
        this.s = new go(this, 0L, 320L, c93.h);
        this.a = bqdVar;
        setClipToPadding(false);
        setPadding(an.M(20.0f), 0, an.M(20.0f), an.M(16.0f));
        v6e v6eVar = new v6e(this, context);
        this.c = v6eVar;
        q28.i(v6eVar);
        v6eVar.setTextSize(1, 16.0f);
        v6eVar.setMaxLines(1);
        v6eVar.setSingleLine();
        v6eVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(v6eVar, hyg.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        jl4.u(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = rw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        textView.setPadding(an.M(8.0f), B < 0.0f ? round : 0, an.M(8.0f), B <= 0.0f ? 0 : round);
        y4h.a(textView);
        Paint.FontMetrics fontMetrics2 = v6eVar.getPaint().getFontMetrics();
        v6eVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, hyg.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(v6eVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - an.M(9.0f)) / an.p), 0.0f, 0.0f));
        w6e w6eVar = new w6e(context);
        this.f = w6eVar;
        q28.i(w6eVar);
        w6eVar.setTextSize(1, 16.0f);
        w6eVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = hyg.c(-2.0f, -1);
        this.e = c;
        addView(w6eVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(oo6.M0(2131751690, null));
        y4h.a(imageView);
        addView(imageView, hyg.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.fg));
        hashSet.add(Integer.valueOf(fqd.gg));
        hashSet.add(Integer.valueOf(fqd.xi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.f(false, this.r));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b) {
            View view = this.h ? this.c : this.f;
            Paint V0 = fqd.V0(this.a);
            if (V0 == null) {
                V0 = fqd.h0;
            }
            Paint paint = V0;
            if (oo6.a0) {
                canvas.drawRect(0.0f, getMeasuredHeight() - 1, view.getRight(), getMeasuredHeight(), paint);
            } else {
                canvas.drawRect(view.getLeft(), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.r = getMeasuredHeight();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.bottomMargin = 0;
        super.onMeasure(makeMeasureSpec, i2);
        if (this.n.getVisibility() == 0) {
            Layout layout = this.f.getLayout();
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - an.M(42.0f)) {
                layoutParams.bottomMargin = an.M(26.0f);
                super.onMeasure(makeMeasureSpec, i2);
            }
        }
        if (getMeasuredHeight() > this.r && !this.h) {
            this.r = getMeasuredHeight();
            invalidate();
        } else {
            int measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            this.s.f(true, measuredHeight);
        }
    }

    public void setHandlesColor(int i) {
        w6e w6eVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || mah.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = w6eVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            w6eVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = w6eVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            w6eVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = w6eVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            w6eVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.c.setTextColor(fqd.u0(i, bqdVar));
        int i2 = fqd.F6;
        int u0 = fqd.u0(i2, bqdVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(fqd.Z(an.M(9.0f), fqd.q1(0.1f, fqd.u0(i2, bqdVar))));
        int u02 = fqd.u0(i, bqdVar);
        w6e w6eVar = this.f;
        w6eVar.setTextColor(u02);
        w6eVar.setLinkTextColor(fqd.u0(i2, bqdVar));
        w6eVar.setHighlightColor(fqd.u0(fqd.fg, bqdVar));
        setHandlesColor(fqd.u0(fqd.gg, bqdVar));
        int i3 = fqd.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(fqd.u0(i3, bqdVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(fqd.d0(fqd.q1(0.1f, fqd.u0(i3, bqdVar)), 1, -1));
    }
}
