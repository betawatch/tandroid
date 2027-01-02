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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xn2 extends LinearLayout implements xue {
    public final ave a;
    public final g67 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public xn2(ave aveVar, Context context, boolean z) {
        super(context);
        this.a = aveVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        g67 g67Var = new g67((byte) 1);
        this.b = g67Var;
        frameLayout.setBackground(g67Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, f2i.e(24, 24, 17));
        LinearLayout j = s98.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView i = dja.i(j, textView, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = i;
        i.setGravity(17);
        i.setMinWidth(pm.M(20.66f));
        i.setPadding(pm.M(6.33f), 0, pm.M(6.33f), 0);
        i.setTextSize(1, 16.0f);
        if (md6.a0) {
            addView(i, f2i.j(13.33f, 0.0f));
            addView(j, f2i.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, f2i.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, f2i.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, f2i.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(i, f2i.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? pm.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? pm.o() : null);
            int i = z ? eve.Q8 : eve.h6;
            ave aveVar = this.a;
            fwe.X(textView, i, aveVar);
            textView.setBackground(z ? eve.Z(pm.M(10.33f), eve.u0(eve.O8, aveVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.e.setTextColor(eve.u0(i, aveVar));
        int u0 = eve.u0(this.n ? eve.Q8 : eve.h6, aveVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? eve.Z(pm.M(10.33f), eve.u0(eve.O8, aveVar)) : null);
        this.b.b = aveVar != null ? aveVar.a() : eve.I.o();
    }
}
