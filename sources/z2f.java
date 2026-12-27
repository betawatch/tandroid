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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class z2f extends FrameLayout implements ypd {
    public final ImageView a;
    public final TextView b;
    public final vz0 c;
    public pn d;
    public String e;
    public boolean f;
    public ShapeDrawable h;

    public z2f(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        addView(imageView, hyg.d(32, 32.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        hrd.X(textView, fqd.A6, null);
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, hyg.d(-1, -2.0f, 55, 68.0f, 7.0f, 54.0f, 0.0f));
        vz0 vz0Var = new vz0((byte) 12, context, this);
        this.c = vz0Var;
        hrd.X(vz0Var, fqd.s6, null);
        vz0Var.setTextSize(1, 13.0f);
        vz0Var.setMaxLines(1);
        vz0Var.setEllipsize(truncateAt);
        vz0Var.setPivotX(0.0f);
        addView(vz0Var, hyg.d(-1, -2.0f, 55, 68.0f, 30.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        hrd.s(imageView2, fqd.u6, null, PorterDuff.Mode.SRC_IN);
        addView(imageView2, hyg.d(32, 32.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawRect(an.M(64.0f), getHeight() - 1, getWidth(), getHeight(), fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.h;
            if (shapeDrawable != null) {
                fqd.B1(fqd.q1(0.1f, fqd.v0(null, fqd.A6, false)), shapeDrawable);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
