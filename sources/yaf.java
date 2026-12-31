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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yaf extends FrameLayout implements tue {
    public final wue a;
    public boolean b;
    public final vaf c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final waf f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final un s;

    public yaf(Context context, wue wueVar) {
        super(context);
        this.r = -1;
        this.s = new un(this, 0L, 320L, t43.h);
        this.a = wueVar;
        setClipToPadding(false);
        setPadding(pm.M(20.0f), 0, pm.M(20.0f), pm.M(16.0f));
        vaf vafVar = new vaf(this, context);
        this.c = vafVar;
        ws7.i(vafVar);
        vafVar.setTextSize(1, 16.0f);
        vafVar.setMaxLines(1);
        vafVar.setSingleLine();
        vafVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(vafVar, g2i.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        of4.v(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = os2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        textView.setPadding(pm.M(8.0f), B < 0.0f ? round : 0, pm.M(8.0f), B <= 0.0f ? 0 : round);
        u8i.a(textView);
        Paint.FontMetrics fontMetrics2 = vafVar.getPaint().getFontMetrics();
        vafVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, g2i.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(vafVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - pm.M(9.0f)) / pm.p), 0.0f, 0.0f));
        waf wafVar = new waf(context);
        this.f = wafVar;
        ws7.i(wafVar);
        wafVar.setTextSize(1, 16.0f);
        wafVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = g2i.c(-2.0f, -1);
        this.e = c;
        addView(wafVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(rf6.M0(2131751690, null));
        u8i.a(imageView);
        addView(imageView, g2i.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.fg));
        hashSet.add(Integer.valueOf(ave.gg));
        hashSet.add(Integer.valueOf(ave.xi));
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
            Paint V0 = ave.V0(this.a);
            if (V0 == null) {
                V0 = ave.h0;
            }
            Paint paint = V0;
            if (rf6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - pm.M(42.0f)) {
                layoutParams.bottomMargin = pm.M(26.0f);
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
        waf wafVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || efi.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = wafVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            wafVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = wafVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            wafVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = wafVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            wafVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.c.setTextColor(ave.u0(i, wueVar));
        int i2 = ave.F6;
        int u0 = ave.u0(i2, wueVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(ave.Z(pm.M(9.0f), ave.q1(0.1f, ave.u0(i2, wueVar))));
        int u02 = ave.u0(i, wueVar);
        waf wafVar = this.f;
        wafVar.setTextColor(u02);
        wafVar.setLinkTextColor(ave.u0(i2, wueVar));
        wafVar.setHighlightColor(ave.u0(ave.fg, wueVar));
        setHandlesColor(ave.u0(ave.gg, wueVar));
        int i3 = ave.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ave.u0(i3, wueVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(ave.d0(ave.q1(0.1f, ave.u0(i3, wueVar)), 1, -1));
    }
}
