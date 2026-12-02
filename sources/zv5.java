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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zv5 extends FrameLayout implements xsb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ cw5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv5(cw5 cw5Var, Context context) {
        super(context);
        this.f = cw5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(etb.L(46, etb.w0(null, etb.R7, false), etb.w0(null, etb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, vxe.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        et2.s(textView, 1, 16.0f);
        cub.X(textView, etb.G6, null);
        addView(textView, vxe.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        cub.X(textView2, etb.y6, null);
        addView(textView2, vxe.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        int w0 = etb.w0(null, etb.R7, false);
        int w02 = etb.w0(null, etb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (w0 == this.d && w02 == this.e) {
                return;
            }
            this.d = w0;
            this.e = w02;
            imageView.setBackground(etb.L(46, w0, w02));
            invalidate();
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
