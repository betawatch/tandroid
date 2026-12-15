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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class vdc extends FrameLayout implements oxb {
    public final rxb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final yi2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public vdc(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), bm.M(12.0f), bm.M(20.0f), bm.M(6.0f));
        LinearLayout i = ms9.i(context, 0);
        addView(i, x2f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        i.addView(textView, x2f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        h9f.a(linearLayout);
        i.addView(linearLayout, x2f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, x2f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.arrows_select);
        linearLayout.addView(imageView, x2f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(bm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        i.addView(textView3, x2f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(bm.M(4.0f), bm.M(3.0f), bm.M(4.0f), bm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        yi2 yi2Var = new yi2(20, rxbVar, context);
        this.n = yi2Var;
        yi2Var.b(vxb.b7, vxb.d7, vxb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, x2f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        zu2.s(textView4, vxb.d5, rxbVar, 1, 14.0f);
        textView4.setText(fi6.M0(2131754992, null));
        linearLayout2.addView(textView4, x2f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, x2f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        h9f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(bm.M(6.0f), bm.M(3.0f), bm.M(6.0f), bm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        h9f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(R.drawable.mini_replace2);
        linearLayout3.addView(imageView2, x2f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(bm.o());
        textView5.setText(fi6.M0(2131755000, null));
        linearLayout3.addView(textView5, x2f.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new yrb(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void updateColors() {
        int i = vxb.A6;
        rxb rxbVar = this.a;
        this.c.setTextColor(vxb.u0(i, rxbVar));
        int i2 = vxb.F6;
        this.d.setTextColor(vxb.u0(i2, rxbVar));
        this.e.setTextColor(vxb.u0(i, rxbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(vxb.u0(i2, rxbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        linearLayout.setBackground(linearLayout.isClickable() ? vxb.V(vxb.p1(0.1f, vxb.v0(null, i2, false)), bm.M(10.0f), bm.M(10.0f)) : null);
        if (linearLayout.isClickable()) {
            h9f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(vxb.V(vxb.u0(vxb.c6, rxbVar), 24, 24));
        int i3 = vxb.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(vxb.u0(i3, rxbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(vxb.u0(i3, rxbVar));
        this.r.setBackground(vxb.V(vxb.p1(0.1f, vxb.u0(i3, rxbVar)), bm.M(8.0f), bm.M(8.0f)));
    }
}
