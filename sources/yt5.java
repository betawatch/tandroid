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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yt5 extends FrameLayout implements hqb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ bu5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt5(bu5 bu5Var, Context context) {
        super(context);
        this.f = bu5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(pqb.L(46, pqb.w0(null, pqb.R7, false), pqb.w0(null, pqb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, que.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ks2.t(textView, 1, 16.0f);
        nrb.X(textView, pqb.G6, null);
        addView(textView, que.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.y6, null);
        addView(textView2, que.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        int w0 = pqb.w0(null, pqb.R7, false);
        int w02 = pqb.w0(null, pqb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (w0 == this.d && w02 == this.e) {
                return;
            }
            this.d = w0;
            this.e = w02;
            imageView.setBackground(pqb.L(46, w0, w02));
            invalidate();
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
