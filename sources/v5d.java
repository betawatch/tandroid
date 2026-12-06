// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class v5d extends FrameLayout implements kvb {
    public final ImageView a;
    public final TextView b;
    public final iy0 c;
    public jm d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public v5d(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, n0f.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qwb.X(textView, svb.G6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, n0f.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        iy0 iy0Var = new iy0((byte) 12, context, this);
        this.c = iy0Var;
        qwb.X(iy0Var, svb.y6, null);
        iy0Var.setTextSize(1, 13.0f);
        iy0Var.setMaxLines(1);
        iy0Var.setEllipsize(truncateAt);
        iy0Var.setPivotX(0.0f);
        addView(iy0Var, n0f.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        qwb.s(imageView2, svb.A6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, n0f.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(ul.M(64.0f), getHeight() - 1, getWidth(), getHeight(), svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                svb.C1(svb.r1(0.1f, svb.x0(null, svb.G6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
