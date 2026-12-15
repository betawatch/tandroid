// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w44 extends FrameLayout implements zxb {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final /* synthetic */ p54 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w44(p54 p54Var, Context context) {
        super(context);
        this.e = p54Var;
        hzb hzbVar = izb.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = gyb.xf;
        cyb cybVar = p54Var.a2;
        izb.s(imageView, i, cybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, l3f.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        jo4.u(16.0f, 2131747853, 1, textView, null);
        izb.X(textView, i, cybVar);
        addView(textView, l3f.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, cybVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(p54Var.y(gyb.b6));
        addView(radialProgressView, l3f.e(-2, -2, 17));
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            this.a.setVisibility(z ? 8 : 0);
            this.b.setVisibility(z ? 8 : 0);
            this.c.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.d ? (int) (ft8.E(8.0f, r0 - r4.c1, 3) * 1.7f) : this.e.i0.getMeasuredHeight() - bm.M(80.0f), TLObject.FLAG_30));
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.y(gyb.b6));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
