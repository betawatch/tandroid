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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y7c extends FrameLayout implements qrb {
    public final trb a;
    public boolean b;
    public final v7c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final w7c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final mm s;

    public y7c(Context context, trb trbVar) {
        super(context);
        this.r = -1;
        this.s = new mm(this, 0L, 320L, v43.h);
        this.a = trbVar;
        setClipToPadding(false);
        setPadding(hl.M(20.0f), 0, hl.M(20.0f), hl.M(16.0f));
        v7c v7cVar = new v7c(this, context);
        this.c = v7cVar;
        lq7.i(v7cVar);
        v7cVar.setTextSize(1, 16.0f);
        v7cVar.setMaxLines(1);
        v7cVar.setSingleLine();
        v7cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(v7cVar, rwe.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        se4.v(14.0f, 2131751418, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = ls2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        textView.setPadding(hl.M(8.0f), B < 0.0f ? round : 0, hl.M(8.0f), B <= 0.0f ? 0 : round);
        c3f.a(textView);
        Paint.FontMetrics fontMetrics2 = v7cVar.getPaint().getFontMetrics();
        v7cVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, rwe.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(v7cVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - hl.M(9.0f)) / hl.p), 0.0f, 0.0f));
        w7c w7cVar = new w7c(context);
        this.f = w7cVar;
        lq7.i(w7cVar);
        w7cVar.setTextSize(1, 16.0f);
        w7cVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = rwe.c(-2.0f, -1);
        this.e = c;
        addView(w7cVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(xd6.M0(2131751724, null));
        c3f.a(imageView);
        addView(imageView, rwe.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.lg));
        hashSet.add(Integer.valueOf(xrb.mg));
        hashSet.add(Integer.valueOf(xrb.Fi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.e(false, this.r));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b) {
            View view = this.h ? this.c : this.f;
            Paint U0 = xrb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            Paint paint = U0;
            if (xd6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - hl.M(42.0f)) {
                layoutParams.bottomMargin = hl.M(26.0f);
                super.onMeasure(makeMeasureSpec, i2);
            }
        }
        if (getMeasuredHeight() > this.r && !this.h) {
            this.r = getMeasuredHeight();
            invalidate();
        } else {
            int measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            this.s.e(true, measuredHeight);
        }
    }

    public void setHandlesColor(int i) {
        w7c w7cVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || x7f.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = w7cVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            w7cVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = w7cVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            w7cVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = w7cVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            w7cVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // qrb
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        this.c.setTextColor(xrb.v0(i, trbVar));
        int i2 = xrb.L6;
        int v0 = xrb.v0(i2, trbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(xrb.b0(hl.M(9.0f), xrb.p1(0.1f, xrb.v0(i2, trbVar))));
        int v02 = xrb.v0(i, trbVar);
        w7c w7cVar = this.f;
        w7cVar.setTextColor(v02);
        w7cVar.setLinkTextColor(xrb.v0(i2, trbVar));
        w7cVar.setHighlightColor(xrb.v0(xrb.lg, trbVar));
        setHandlesColor(xrb.v0(xrb.mg, trbVar));
        int i3 = xrb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(xrb.v0(i3, trbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(xrb.f0(xrb.p1(0.1f, xrb.v0(i3, trbVar)), 1, -1));
    }
}
