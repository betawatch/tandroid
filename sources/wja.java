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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wja extends LinearLayout implements tie {
    public final wie a;
    public final rb7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public wja(Context context, wie wieVar) {
        super(context);
        this.n = true;
        this.a = wieVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        rb7 rb7Var = new rb7((byte) 1);
        this.b = rb7Var;
        frameLayout.setBackground(rb7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, nqh.e(24, 24, 17));
        LinearLayout j = g59.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = g59.l(j, textView, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setTextSize(1, 13.0f);
        TextView l2 = g59.l(j, l, nqh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = l2;
        l2.setTextSize(1, 16.0f);
        if (ki6.a0) {
            addView(l2, nqh.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, nqh.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, nqh.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, nqh.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, nqh.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(l2, nqh.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.h6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // tie
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.e.setTextColor(aje.u0(i, wieVar));
        this.f.setTextColor(aje.u0(aje.s6, wieVar));
        this.h.setTextColor(aje.u0(aje.h6, wieVar));
        this.b.b = this.n && (wieVar == null ? aje.I.o() : wieVar.a());
    }
}
