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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class zm5 extends FrameLayout implements c6c {
    public t3b a;
    public t3b b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        t3b t3bVar = this.a;
        m7c.q(t3bVar);
        ImageView imageView = this.c;
        m7c.q(imageView);
        t3bVar.setTextColor(i2);
        t3bVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        t3b t3bVar = this.b;
        t3bVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        t3bVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, cm.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public t3b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public t3b getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        t3b t3bVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        t3b t3bVar2 = this.b;
        int textHeight = (i5 - t3bVar2.getTextHeight()) / 2;
        int M2 = on6.a0 ? cm.M(b2) : 0;
        t3bVar2.layout(M2, textHeight, t3bVar2.getMeasuredWidth() + M2, t3bVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - t3bVar.getTextHeight()) / 2;
        if (on6.a0) {
            M = (getMeasuredWidth() - t3bVar.getMeasuredWidth()) - cm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = cm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        t3bVar.layout(M, textHeight2, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = cm.M(5.0f);
            int M4 = !on6.a0 ? cm.M(b) : (i6 - imageView2.getMeasuredWidth()) - cm.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = on6.a0 ? cm.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - cm.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = cm.M(48.0f);
        t3b t3bVar = this.b;
        t3bVar.measure(wz8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - cm.M(r2 + 71)) - t3bVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, cm.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        t3b t3bVar = this.a;
        m7c.q(t3bVar);
        t3bVar.setTextColor(i);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.r.setColor(j6c.v0(null, j6c.Pg, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
