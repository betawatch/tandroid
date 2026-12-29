// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zz5 extends FrameLayout implements rle {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ c06 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz5(c06 c06Var, Context context) {
        super(context);
        this.f = c06Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(yle.J(46, yle.v0(null, yle.L7, false), yle.v0(null, yle.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, euh.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        eu2.t(textView, 1, 16.0f);
        ane.X(textView, yle.A6, null);
        addView(textView, euh.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.s6, null);
        addView(textView2, euh.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), TLObject.FLAG_30));
    }

    @Override // rle
    public final void updateColors() {
        int v0 = yle.v0(null, yle.L7, false);
        int v02 = yle.v0(null, yle.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(yle.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
