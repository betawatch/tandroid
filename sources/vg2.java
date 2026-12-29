// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vg2 extends FrameLayout implements rle {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final ule d;
    public int e;

    public vg2(Context context, ule uleVar) {
        super(context);
        this.d = uleVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = yle.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.x(frameLayout, background, i, uleVar, mode);
        addView(frameLayout, euh.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(yle.pf), mode));
        imageView.setPadding(0, nm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, nm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        ane.X(textView, yle.h1(uleVar) ? yle.Bi : yle.qf, uleVar);
        textView.setTypeface(nm.o());
        addView(textView, euh.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (yle.h1(uleVar)) {
            int i2 = yle.xi;
            ane.B(frameLayout, yle.Z(0, a(i2)), ane.M(i2), uleVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        ule uleVar = this.d;
        Integer valueOf = uleVar != null ? Integer.valueOf(uleVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : yle.v0(null, i, false);
    }

    public FrameLayout getBackgroundLayout() {
        return this.c;
    }

    public ImageView getImageView() {
        return this.b;
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // rle
    public final void updateColors() {
        try {
            int a = a(yle.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
