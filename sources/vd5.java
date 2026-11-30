// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class vd5 extends FrameLayout implements qrb {
    public xpa a;
    public xpa b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        xpa xpaVar = this.a;
        vsb.q(xpaVar);
        ImageView imageView = this.c;
        vsb.q(imageView);
        xpaVar.setTextColor(i2);
        xpaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        xpa xpaVar = this.b;
        xpaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        xpaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, hl.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public xpa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public xpa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, this.r);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        CharSequence text2 = this.b.getText();
        if (TextUtils.isEmpty(text2)) {
            accessibilityNodeInfo.setText(text);
            return;
        }
        accessibilityNodeInfo.setText(((Object) text) + ": " + ((Object) text2));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        byte b = this.n;
        byte b2 = this.e;
        xpa xpaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        xpa xpaVar2 = this.b;
        int textHeight = (i5 - xpaVar2.getTextHeight()) / 2;
        int M2 = xd6.a0 ? hl.M(b2) : 0;
        xpaVar2.layout(M2, textHeight, xpaVar2.getMeasuredWidth() + M2, xpaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - xpaVar.getTextHeight()) / 2;
        if (xd6.a0) {
            M = (getMeasuredWidth() - xpaVar.getMeasuredWidth()) - hl.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = hl.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        xpaVar.layout(M, textHeight2, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = hl.M(5.0f);
            int M4 = !xd6.a0 ? hl.M(b) : (i6 - imageView2.getMeasuredWidth()) - hl.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = xd6.a0 ? hl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - hl.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = hl.M(48.0f);
        xpa xpaVar = this.b;
        xpaVar.measure(tn8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - hl.M(r2 + 71)) - xpaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, hl.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        xpa xpaVar = this.a;
        vsb.q(xpaVar);
        xpaVar.setTextColor(i);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.r.setColor(xrb.w0(null, xrb.Xg, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
