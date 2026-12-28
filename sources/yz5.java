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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yz5 extends FrameLayout implements tie {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ b06 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz5(b06 b06Var, Context context) {
        super(context);
        this.f = b06Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(aje.J(46, aje.v0(null, aje.L7, false), aje.v0(null, aje.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, nqh.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        du2.t(textView, 1, 16.0f);
        cke.X(textView, aje.A6, null);
        addView(textView, nqh.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.s6, null);
        addView(textView2, nqh.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        int v0 = aje.v0(null, aje.L7, false);
        int v02 = aje.v0(null, aje.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(aje.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
