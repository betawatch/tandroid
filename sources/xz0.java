// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xz0 extends FrameLayout {
    public final zn a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public xz0(int i, krd krdVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(ord.K0(krdVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        qsd.s(imageView, ord.D5, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.e(56, 48, (qo6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        qsd.s(imageView2, ord.b7, krdVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, tzg.e(56, 48, (qo6.a0 ? 3 : 5) | 16));
        zn znVar = new zn(context);
        this.a = znVar;
        znVar.setLines(1);
        znVar.setSingleLine(true);
        znVar.setGravity(1);
        znVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            qsd.X(znVar, ord.d5, krdVar);
            znVar.setTextSize(1, 16.0f);
            addView(znVar, tzg.e(-2, -2, (qo6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            znVar.setGravity(17);
            qsd.X(znVar, ord.d5, krdVar);
            znVar.setTextSize(1, 14.0f);
            znVar.setTypeface(an.o());
            addView(znVar, tzg.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            znVar.setGravity(17);
            qsd.X(znVar, ord.Bi, krdVar);
            znVar.setTextSize(1, 14.0f);
            znVar.setTypeface(an.o());
            znVar.setBackground(grd.e(ord.u0(ord.xi, krdVar), 6.0f));
            addView(znVar, tzg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        zn znVar = this.a;
        znVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            znVar.setPadding(an.M(z ? 21.0f : 16.0f), 0, an.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = qo6.a0;
        if (z) {
            znVar.setPadding(an.M(z2 ? 21.0f : 72.0f), 0, an.M(qo6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(qo6.a0 ? 0 : an.M(5.0f), 0, qo6.a0 ? an.M(5.0f) : 5, 0);
        } else {
            znVar.setPadding(an.M(z2 ? 16.0f : 72.0f), 0, an.M(qo6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public zn getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        int i3 = b == 2 ? 80 : 48;
        if (b == 0) {
            i = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(i3), TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        this.e = z;
        this.c.setImageResource(z ? R.drawable.checkbig : 0);
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setIconColor(int i) {
        this.b.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
