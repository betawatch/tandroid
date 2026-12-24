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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w84 extends FrameLayout implements e8c {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final /* synthetic */ p94 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w84(p94 p94Var, Context context) {
        super(context);
        this.e = p94Var;
        m9c m9cVar = n9c.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = l8c.xf;
        h8c h8cVar = p94Var.d2;
        n9c.s(imageView, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, mgf.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        rl4.u(16.0f, 2131747773, 1, textView, null);
        n9c.X(textView, i, h8cVar);
        addView(textView, mgf.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, h8cVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(p94Var.y(l8c.b6));
        addView(radialProgressView, mgf.e(-2, -2, 17));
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.d ? (int) (j19.E(8.0f, r0 - r4.f1, 3) * 1.7f) : this.e.l0.getMeasuredHeight() - cn.M(80.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.y(l8c.b6));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
