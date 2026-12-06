// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class via extends LinearLayout implements kvb {
    public final nvb a;
    public final ha7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public via(Context context, nvb nvbVar) {
        super(context);
        this.n = true;
        this.a = nvbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ha7 ha7Var = new ha7((byte) 1);
        this.b = ha7Var;
        frameLayout.setBackground(ha7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, n0f.e(24, 24, 17));
        LinearLayout j = to9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = er8.m(j, textView, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = er8.m(j, m, n0f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (fg6.a0) {
            addView(m2, n0f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, n0f.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, n0f.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, n0f.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, n0f.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, n0f.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.n6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.e.setTextColor(svb.w0(i, nvbVar));
        this.f.setTextColor(svb.w0(svb.y6, nvbVar));
        this.h.setTextColor(svb.w0(svb.n6, nvbVar));
        this.b.b = this.n && (nvbVar == null ? svb.I.o() : nvbVar.b());
    }
}
