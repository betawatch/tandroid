// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class vaf extends FrameLayout implements xue {
    public final ave a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final cg2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public vaf(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        setClipToPadding(false);
        setPadding(pm.M(20.0f), pm.M(12.0f), pm.M(20.0f), pm.M(6.0f));
        LinearLayout j = s98.j(context, 0);
        addView(j, f2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.r1("fonts/rextrabold.ttf"));
        j.addView(textView, f2i.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(pm.M(6.0f), pm.M(1.0f), pm.M(2.0f), pm.M(1.0f));
        bai.a(linearLayout);
        j.addView(linearLayout, f2i.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, f2i.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.arrows_select);
        linearLayout.addView(imageView, f2i.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(pm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.r1("fonts/rextrabold.ttf"));
        j.addView(textView3, f2i.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(pm.M(4.0f), pm.M(3.0f), pm.M(4.0f), pm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        cg2 cg2Var = new cg2(20, aveVar, context);
        this.n = cg2Var;
        cg2Var.b(eve.b7, eve.d7, eve.e7);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(false, false);
        cg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(cg2Var, f2i.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        vd4.x(textView4, eve.d5, aveVar, 1, 14.0f);
        textView4.setText(md6.M0(2131754992, null));
        linearLayout2.addView(textView4, f2i.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, f2i.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        bai.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(pm.M(6.0f), pm.M(3.0f), pm.M(6.0f), pm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, f2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        bai.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(R.drawable.mini_replace2);
        linearLayout3.addView(imageView2, f2i.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(pm.o());
        textView5.setText(md6.M0(2131755000, null));
        linearLayout3.addView(textView5, f2i.r(-2, -2, 16));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3) {
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
        this.e.setText(charSequence3);
        this.f.setVisibility(onClickListener != null ? 0 : 8);
        LinearLayout linearLayout = this.b;
        linearLayout.setOnClickListener(onClickListener);
        linearLayout.setClickable(onClickListener != null);
        this.n.a(z, false);
        int i = onClickListener2 != null ? 0 : 8;
        LinearLayout linearLayout2 = this.h;
        linearLayout2.setVisibility(i);
        linearLayout2.setOnClickListener(onClickListener2);
        int i2 = onClickListener3 != null ? 0 : 8;
        LinearLayout linearLayout3 = this.r;
        linearLayout3.setVisibility(i2);
        linearLayout3.setOnClickListener(new ppe(this, onClickListener3, (byte) 6));
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.c.setTextColor(eve.u0(i, aveVar));
        int i2 = eve.F6;
        this.d.setTextColor(eve.u0(i2, aveVar));
        this.e.setTextColor(eve.u0(i, aveVar));
        this.f.setColorFilter(new PorterDuffColorFilter(eve.u0(i2, aveVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        linearLayout.setBackground(linearLayout.isClickable() ? eve.W(eve.q1(0.1f, eve.v0(null, i2, false)), pm.M(10.0f), pm.M(10.0f)) : null);
        if (linearLayout.isClickable()) {
            bai.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(eve.W(eve.u0(eve.c6, aveVar), 24, 24));
        int i3 = eve.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(eve.u0(i3, aveVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(eve.u0(i3, aveVar));
        this.r.setBackground(eve.W(eve.q1(0.1f, eve.u0(i3, aveVar)), pm.M(8.0f), pm.M(8.0f)));
    }
}
