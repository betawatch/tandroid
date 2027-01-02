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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zaf extends FrameLayout implements xue {
    public final ave a;
    public boolean b;
    public final waf c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final xaf f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final un s;

    public zaf(Context context, ave aveVar) {
        super(context);
        this.r = -1;
        this.s = new un(this, 0L, 320L, q33.h);
        this.a = aveVar;
        setClipToPadding(false);
        setPadding(pm.M(20.0f), 0, pm.M(20.0f), pm.M(16.0f));
        waf wafVar = new waf(this, context);
        this.c = wafVar;
        jq7.i(wafVar);
        wafVar.setTextSize(1, 16.0f);
        wafVar.setMaxLines(1);
        wafVar.setSingleLine();
        wafVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(wafVar, f2i.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        vd4.v(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = sr2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        textView.setPadding(pm.M(8.0f), B < 0.0f ? round : 0, pm.M(8.0f), B <= 0.0f ? 0 : round);
        bai.a(textView);
        Paint.FontMetrics fontMetrics2 = wafVar.getPaint().getFontMetrics();
        wafVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, f2i.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(wafVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - pm.M(9.0f)) / pm.p), 0.0f, 0.0f));
        xaf xafVar = new xaf(context);
        this.f = xafVar;
        jq7.i(xafVar);
        xafVar.setTextSize(1, 16.0f);
        xafVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = f2i.c(-2.0f, -1);
        this.e = c;
        addView(xafVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(md6.M0(2131751690, null));
        bai.a(imageView);
        addView(imageView, f2i.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.fg));
        hashSet.add(Integer.valueOf(eve.gg));
        hashSet.add(Integer.valueOf(eve.xi));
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
            Paint V0 = eve.V0(this.a);
            if (V0 == null) {
                V0 = eve.h0;
            }
            Paint paint = V0;
            if (md6.a0) {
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
        xaf xafVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || dgi.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = xafVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            xafVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = xafVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            xafVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = xafVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            xafVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.c.setTextColor(eve.u0(i, aveVar));
        int i2 = eve.F6;
        int u0 = eve.u0(i2, aveVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(eve.Z(pm.M(9.0f), eve.q1(0.1f, eve.u0(i2, aveVar))));
        int u02 = eve.u0(i, aveVar);
        xaf xafVar = this.f;
        xafVar.setTextColor(u02);
        xafVar.setLinkTextColor(eve.u0(i2, aveVar));
        xafVar.setHighlightColor(eve.u0(eve.fg, aveVar));
        setHandlesColor(eve.u0(eve.gg, aveVar));
        int i3 = eve.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(eve.u0(i3, aveVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(eve.d0(eve.q1(0.1f, eve.u0(i3, aveVar)), 1, -1));
    }
}
