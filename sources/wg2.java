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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wg2 extends FrameLayout implements kvb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final nvb d;
    public int e;

    public wg2(Context context, nvb nvbVar) {
        super(context);
        this.d = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = svb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.x(frameLayout, background, i, nvbVar, mode);
        addView(frameLayout, n0f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(svb.vf), mode));
        imageView.setPadding(0, ul.M(2.0f), 0, 0);
        frameLayout.addView(imageView, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, ul.M(1.0f));
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, svb.i1(nvbVar) ? svb.Fa : svb.wf, nvbVar);
        textView.setTypeface(ul.o());
        addView(textView, n0f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (svb.i1(nvbVar)) {
            int i2 = svb.Ea;
            qwb.B(frameLayout, svb.b0(0, a(i2)), qwb.M(i2), nvbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        nvb nvbVar = this.d;
        Integer valueOf = nvbVar != null ? Integer.valueOf(nvbVar.j(i)) : null;
        return valueOf != null ? valueOf.intValue() : svb.x0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            int a = a(svb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
