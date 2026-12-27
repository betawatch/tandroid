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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class xn5 extends FrameLayout implements hrd {
    public i5b a;
    public i5b b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        i5b i5bVar = this.a;
        qsd.q(i5bVar);
        ImageView imageView = this.c;
        qsd.q(imageView);
        i5bVar.setTextColor(i2);
        i5bVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        i5b i5bVar = this.b;
        i5bVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        i5bVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, an.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public i5b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public i5b getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        i5b i5bVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        i5b i5bVar2 = this.b;
        int textHeight = (i5 - i5bVar2.getTextHeight()) / 2;
        int M2 = qo6.a0 ? an.M(b2) : 0;
        i5bVar2.layout(M2, textHeight, i5bVar2.getMeasuredWidth() + M2, i5bVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - i5bVar.getTextHeight()) / 2;
        if (qo6.a0) {
            M = (getMeasuredWidth() - i5bVar.getMeasuredWidth()) - an.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = an.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        i5bVar.layout(M, textHeight2, i5bVar.getMeasuredWidth() + M, i5bVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = an.M(5.0f);
            int M4 = !qo6.a0 ? an.M(b) : (i6 - imageView2.getMeasuredWidth()) - an.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = qo6.a0 ? an.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - an.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(48.0f);
        i5b i5bVar = this.b;
        i5bVar.measure(g19.g(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - an.M(r2 + 71)) - i5bVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, an.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        i5b i5bVar = this.a;
        qsd.q(i5bVar);
        i5bVar.setTextColor(i);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.r.setColor(ord.v0(null, ord.Pg, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
