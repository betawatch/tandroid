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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class wf5 extends FrameLayout implements evb {
    public gta a;
    public gta b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        gta gtaVar = this.a;
        jwb.q(gtaVar);
        ImageView imageView = this.c;
        jwb.q(imageView);
        gtaVar.setTextColor(i2);
        gtaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        gta gtaVar = this.b;
        gtaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        gtaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, pl.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public gta getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public gta getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        gta gtaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        gta gtaVar2 = this.b;
        int textHeight = (i5 - gtaVar2.getTextHeight()) / 2;
        int M2 = ag6.a0 ? pl.M(b2) : 0;
        gtaVar2.layout(M2, textHeight, gtaVar2.getMeasuredWidth() + M2, gtaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - gtaVar.getTextHeight()) / 2;
        if (ag6.a0) {
            M = (getMeasuredWidth() - gtaVar.getMeasuredWidth()) - pl.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = pl.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        gtaVar.layout(M, textHeight2, gtaVar.getMeasuredWidth() + M, gtaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = pl.M(5.0f);
            int M4 = !ag6.a0 ? pl.M(b) : (i6 - imageView2.getMeasuredWidth()) - pl.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = ag6.a0 ? pl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - pl.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = pl.M(48.0f);
        gta gtaVar = this.b;
        gtaVar.measure(xq8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - pl.M(r2 + 71)) - gtaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, pl.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        gta gtaVar = this.a;
        jwb.q(gtaVar);
        gtaVar.setTextColor(i);
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.r.setColor(lvb.w0(null, lvb.Xg, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
