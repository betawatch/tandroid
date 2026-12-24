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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x56 extends FrameLayout implements e8c {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ a66 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x56(a66 a66Var, Context context) {
        super(context);
        this.f = a66Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(l8c.J(46, l8c.v0(null, l8c.L7, false), l8c.v0(null, l8c.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, mgf.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ax2.t(textView, 1, 16.0f);
        n9c.X(textView, l8c.A6, null);
        addView(textView, mgf.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, l8c.s6, null);
        addView(textView2, mgf.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        int v0 = l8c.v0(null, l8c.L7, false);
        int v02 = l8c.v0(null, l8c.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(l8c.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
