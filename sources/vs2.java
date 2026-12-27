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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vs2 extends LinearLayout implements ypd {
    public final bqd a;
    public final ei7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public vs2(bqd bqdVar, Context context, boolean z) {
        super(context);
        this.a = bqdVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ei7 ei7Var = new ei7((byte) 1);
        this.b = ei7Var;
        frameLayout.setBackground(ei7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, hyg.e(24, 24, 17));
        LinearLayout j = dd9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = dd9.l(j, textView, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setGravity(17);
        l.setMinWidth(an.M(20.66f));
        l.setPadding(an.M(6.33f), 0, an.M(6.33f), 0);
        l.setTextSize(1, 16.0f);
        if (oo6.a0) {
            addView(l, hyg.j(13.33f, 0.0f));
            addView(j, hyg.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, hyg.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, hyg.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, hyg.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(l, hyg.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? an.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setTitle(CharSequence charSequence) {
        this.e.setText(charSequence);
    }

    public void setUnreadMode(boolean z) {
        if (this.n != z) {
            this.n = z;
            float f = z ? 13.0f : 16.0f;
            TextView textView = this.f;
            textView.setTextSize(1, f);
            textView.setTypeface(z ? an.o() : null);
            int i = z ? fqd.Q8 : fqd.h6;
            bqd bqdVar = this.a;
            hrd.X(textView, i, bqdVar);
            textView.setBackground(z ? fqd.Z(an.M(10.33f), fqd.u0(fqd.O8, bqdVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.e.setTextColor(fqd.u0(i, bqdVar));
        int u0 = fqd.u0(this.n ? fqd.Q8 : fqd.h6, bqdVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? fqd.Z(an.M(10.33f), fqd.u0(fqd.O8, bqdVar)) : null);
        this.b.b = bqdVar != null ? bqdVar.a() : fqd.I.o();
    }
}
