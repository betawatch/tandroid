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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xsa extends LinearLayout implements c6c {
    public final f6c a;
    public final qh7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public xsa(Context context, f6c f6cVar) {
        super(context);
        this.n = true;
        this.a = f6cVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        qh7 qh7Var = new qh7((byte) 1);
        this.b = qh7Var;
        frameLayout.setBackground(qh7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, zdf.e(24, 24, 17));
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = wz8.m(k, textView, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = wz8.m(k, m, zdf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (on6.a0) {
            addView(m2, zdf.t(-2, -2, 16, 20, 0, 0, 0));
            addView(k, zdf.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, zdf.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, zdf.t(28, 28, 19, 18, 0, 0, 0));
            addView(k, zdf.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, zdf.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.h6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // c6c
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.e.setTextColor(j6c.u0(i, f6cVar));
        this.f.setTextColor(j6c.u0(j6c.s6, f6cVar));
        this.h.setTextColor(j6c.u0(j6c.h6, f6cVar));
        this.b.b = this.n && (f6cVar == null ? j6c.I.o() : f6cVar.a());
    }
}
