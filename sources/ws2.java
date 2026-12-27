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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ws2 extends LinearLayout implements hrd {
    public final krd a;
    public final si7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public ws2(krd krdVar, Context context, boolean z) {
        super(context);
        this.a = krdVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        si7 si7Var = new si7((byte) 1);
        this.b = si7Var;
        frameLayout.setBackground(si7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, tzg.e(24, 24, 17));
        LinearLayout j = de9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = de9.l(j, textView, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setGravity(17);
        l.setMinWidth(an.M(20.66f));
        l.setPadding(an.M(6.33f), 0, an.M(6.33f), 0);
        l.setTextSize(1, 16.0f);
        if (qo6.a0) {
            addView(l, tzg.j(13.33f, 0.0f));
            addView(j, tzg.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, tzg.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, tzg.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, tzg.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(l, tzg.j(0.0f, 13.33f));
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

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.O8));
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
            int i = z ? ord.Q8 : ord.h6;
            krd krdVar = this.a;
            qsd.X(textView, i, krdVar);
            textView.setBackground(z ? ord.Z(an.M(10.33f), ord.u0(ord.O8, krdVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // hrd
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        this.e.setTextColor(ord.u0(i, krdVar));
        int u0 = ord.u0(this.n ? ord.Q8 : ord.h6, krdVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? ord.Z(an.M(10.33f), ord.u0(ord.O8, krdVar)) : null);
        this.b.b = krdVar != null ? krdVar.a() : ord.I.o();
    }
}
