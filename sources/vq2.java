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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vq2 extends LinearLayout implements zxb {
    public final cyb a;
    public final ac7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public vq2(cyb cybVar, Context context, boolean z) {
        super(context);
        this.a = cybVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ac7 ac7Var = new ac7((byte) 1);
        this.b = ac7Var;
        frameLayout.setBackground(ac7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, l3f.e(24, 24, 17));
        LinearLayout i = ss9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = ft8.m(i, textView, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(bm.M(20.66f));
        m.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (ki6.a0) {
            addView(m, l3f.j(13.33f, 0.0f));
            addView(i, l3f.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, l3f.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, l3f.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(i, l3f.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, l3f.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? bm.o() : null);
            int i = z ? gyb.Q8 : gyb.h6;
            cyb cybVar = this.a;
            izb.X(textView, i, cybVar);
            textView.setBackground(z ? gyb.Y(bm.M(10.33f), gyb.u0(gyb.O8, cybVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // zxb
    public final void updateColors() {
        int i = gyb.A6;
        cyb cybVar = this.a;
        this.e.setTextColor(gyb.u0(i, cybVar));
        int u0 = gyb.u0(this.n ? gyb.Q8 : gyb.h6, cybVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? gyb.Y(bm.M(10.33f), gyb.u0(gyb.O8, cybVar)) : null);
        this.b.b = cybVar != null ? cybVar.a() : gyb.I.o();
    }
}
