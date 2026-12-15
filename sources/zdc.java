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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zdc extends FrameLayout implements oxb {
    public final rxb a;
    public boolean b;
    public final wdc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final xdc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final gn s;

    public zdc(Context context, rxb rxbVar) {
        super(context);
        this.r = -1;
        this.s = new gn(this, 0L, 320L, f73.h);
        this.a = rxbVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        wdc wdcVar = new wdc(this, context);
        this.c = wdcVar;
        ov7.i(wdcVar);
        wdcVar.setTextSize(1, 16.0f);
        wdcVar.setMaxLines(1);
        wdcVar.setSingleLine();
        wdcVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(wdcVar, x2f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        go4.u(14.0f, 2131751420, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float A = zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(A) * 2.0f);
        textView.setPadding(bm.M(8.0f), A < 0.0f ? round : 0, bm.M(8.0f), A <= 0.0f ? 0 : round);
        h9f.a(textView);
        Paint.FontMetrics fontMetrics2 = wdcVar.getPaint().getFontMetrics();
        wdcVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, x2f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(wdcVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - bm.M(9.0f)) / bm.p), 0.0f, 0.0f));
        xdc xdcVar = new xdc(context);
        this.f = xdcVar;
        ov7.i(xdcVar);
        xdcVar.setTextSize(1, 16.0f);
        xdcVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = x2f.c(-2.0f, -1);
        this.e = c;
        addView(xdcVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(fi6.M0(2131751726, null));
        h9f.a(imageView);
        addView(imageView, x2f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.fg));
        hashSet.add(Integer.valueOf(vxb.gg));
        hashSet.add(Integer.valueOf(vxb.xi));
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
            Paint T0 = vxb.T0(this.a);
            if (T0 == null) {
                T0 = vxb.h0;
            }
            Paint paint = T0;
            if (fi6.a0) {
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
            this.s.e(true, measuredHeight);
        }
    }

    public void setHandlesColor(int i) {
        xdc xdcVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || hef.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = xdcVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            xdcVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = xdcVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            xdcVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = xdcVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            xdcVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // oxb
    public final void updateColors() {
        int i = vxb.A6;
        rxb rxbVar = this.a;
        this.c.setTextColor(vxb.u0(i, rxbVar));
        int i2 = vxb.F6;
        int u0 = vxb.u0(i2, rxbVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(vxb.Y(bm.M(9.0f), vxb.p1(0.1f, vxb.u0(i2, rxbVar))));
        int u02 = vxb.u0(i, rxbVar);
        xdc xdcVar = this.f;
        xdcVar.setTextColor(u02);
        xdcVar.setLinkTextColor(vxb.u0(i2, rxbVar));
        xdcVar.setHighlightColor(vxb.u0(vxb.fg, rxbVar));
        setHandlesColor(vxb.u0(vxb.gg, rxbVar));
        int i3 = vxb.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(vxb.u0(i3, rxbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(vxb.c0(vxb.p1(0.1f, vxb.u0(i3, rxbVar)), 1, -1));
    }
}
