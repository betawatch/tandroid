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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zgc extends FrameLayout implements h0c {
    public final k0c a;
    public boolean b;
    public final wgc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final xgc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final gn s;

    public zgc(Context context, k0c k0cVar) {
        super(context);
        this.r = -1;
        this.s = new gn(this, 0L, 320L, a73.h);
        this.a = k0cVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        wgc wgcVar = new wgc(this, context);
        this.c = wgcVar;
        xw7.i(wgcVar);
        wgcVar.setTextSize(1, 16.0f);
        wgcVar.setMaxLines(1);
        wgcVar.setSingleLine();
        wgcVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(wgcVar, n6f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        ho4.u(14.0f, 2131751417, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float A = xu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(A) * 2.0f);
        textView.setPadding(bm.M(8.0f), A < 0.0f ? round : 0, bm.M(8.0f), A <= 0.0f ? 0 : round);
        bdf.a(textView);
        Paint.FontMetrics fontMetrics2 = wgcVar.getPaint().getFontMetrics();
        wgcVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, n6f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(wgcVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - bm.M(9.0f)) / bm.p), 0.0f, 0.0f));
        xgc xgcVar = new xgc(context);
        this.f = xgcVar;
        xw7.i(xgcVar);
        xgcVar.setTextSize(1, 16.0f);
        xgcVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = n6f.c(-2.0f, -1);
        this.e = c;
        addView(xgcVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(wi6.M0(2131751723, null));
        bdf.a(imageView);
        addView(imageView, n6f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.fg));
        hashSet.add(Integer.valueOf(p0c.gg));
        hashSet.add(Integer.valueOf(p0c.xi));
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
            Paint U0 = p0c.U0(this.a);
            if (U0 == null) {
                U0 = p0c.h0;
            }
            Paint paint = U0;
            if (wi6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - bm.M(42.0f)) {
                layoutParams.bottomMargin = bm.M(26.0f);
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
        xgc xgcVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || aif.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = xgcVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            xgcVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = xgcVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            xgcVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = xgcVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            xgcVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.c.setTextColor(p0c.u0(i, k0cVar));
        int i2 = p0c.F6;
        int u0 = p0c.u0(i2, k0cVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(p0c.Z(bm.M(9.0f), p0c.p1(0.1f, p0c.u0(i2, k0cVar))));
        int u02 = p0c.u0(i, k0cVar);
        xgc xgcVar = this.f;
        xgcVar.setTextColor(u02);
        xgcVar.setLinkTextColor(p0c.u0(i2, k0cVar));
        xgcVar.setHighlightColor(p0c.u0(p0c.fg, k0cVar));
        setHandlesColor(p0c.u0(p0c.gg, k0cVar));
        int i3 = p0c.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(p0c.u0(i3, k0cVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(p0c.d0(p0c.p1(0.1f, p0c.u0(i3, k0cVar)), 1, -1));
    }
}
