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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xy0 extends FrameLayout {
    public final mn a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public xy0(int i, ule uleVar, Context context) {
        super(context);
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(yle.K0(uleVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ane.s(imageView, yle.D5, uleVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, euh.e(56, 48, (fj6.a0 ? 5 : 3) | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        ane.s(imageView2, yle.b7, uleVar, PorterDuff.Mode.SRC_IN);
        addView(imageView2, euh.e(56, 48, (fj6.a0 ? 3 : 5) | 16));
        mn mnVar = new mn(context);
        this.a = mnVar;
        mnVar.setLines(1);
        mnVar.setSingleLine(true);
        mnVar.setGravity(1);
        mnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0 || i == 4) {
            ane.X(mnVar, yle.d5, uleVar);
            mnVar.setTextSize(1, 16.0f);
            addView(mnVar, euh.e(-2, -2, (fj6.a0 ? 5 : 3) | 16));
            return;
        }
        if (i == 1) {
            mnVar.setGravity(17);
            ane.X(mnVar, yle.d5, uleVar);
            mnVar.setTextSize(1, 14.0f);
            mnVar.setTypeface(nm.o());
            addView(mnVar, euh.c(-1.0f, -1));
            return;
        }
        if (i == 2) {
            mnVar.setGravity(17);
            ane.X(mnVar, yle.Bi, uleVar);
            mnVar.setTextSize(1, 14.0f);
            mnVar.setTypeface(nm.o());
            mnVar.setBackground(qle.e(yle.u0(yle.xi, uleVar), 6.0f));
            addView(mnVar, euh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        }
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        mn mnVar = this.a;
        mnVar.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            mnVar.setPadding(nm.M(z ? 21.0f : 16.0f), 0, nm.M(z ? 21.0f : 16.0f), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = fj6.a0;
        if (z) {
            mnVar.setPadding(nm.M(z2 ? 21.0f : 72.0f), 0, nm.M(fj6.a0 ? 72.0f : 21.0f), 0);
            imageView.setPadding(fj6.a0 ? 0 : nm.M(5.0f), 0, fj6.a0 ? nm.M(5.0f) : 5, 0);
        } else {
            mnVar.setPadding(nm.M(z2 ? 16.0f : 72.0f), 0, nm.M(fj6.a0 ? 72.0f : 16.0f), 0);
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    public ImageView getImageView() {
        return this.b;
    }

    public mn getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(i3), TLObject.FLAG_30));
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
