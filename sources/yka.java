// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yka extends FrameLayout implements tue {
    public final wue a;
    public final f09 b;
    public final View c;

    public yka(int i, Context context, boolean z, wue wueVar, d5a d5aVar) {
        super(context);
        this.a = wueVar;
        f09 f09Var = new f09(context, wueVar);
        f09Var.I0 = true;
        this.b = f09Var;
        int i2 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i2, wueVar), 2, -1);
        xve M = bwe.M(i2);
        f09Var.setBackground(d0);
        bwe.j(f09Var, d0, null, M, wueVar);
        addView(f09Var, g2i.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = ave.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{ave.q1(0.4f, ave.u0(i3, wueVar)), ave.u0(i3, wueVar)}));
        addView(view, g2i.c(60.0f, -1));
        k61 k61Var = new k61(wueVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) rf6.M0(z ? 2131747930 : 2131747928, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new fn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        k61Var.i(spannableStringBuilder, false, true);
        addView(k61Var, g2i.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        k61Var.setOnClickListener(new nea(d5aVar, (byte) 3));
        aa6 aa6Var = new aa6(context, wueVar);
        aa6Var.setTextSize(1, 13.0f);
        aa6Var.setTextAlignment(4);
        aa6Var.setGravity(17);
        bwe.X(aa6Var, ave.A6, wueVar);
        bwe.G(aa6Var, ave.h6, wueVar);
        aa6Var.setLineSpacing(pm.M(3.0f), 1.0f);
        SpannableStringBuilder S2 = pm.S2(rf6.M0(z ? 2131747929 : 2131747927, null), -1, 2, new d5a(d5aVar, (byte) 21), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(gg7.w1(i).r4.j2.f()));
        spannableString2.setSpan(new xef(pm.o()), 0, spannableString2.length(), 33);
        aa6Var.setText(pm.L2(S2, spannableString2, "%s"));
        addView(aa6Var, g2i.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(145.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        wue wueVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = ave.X5;
                    gradientDrawable.setColors(new int[]{ave.q1(0.4f, ave.u0(i, wueVar)), ave.u0(i, wueVar)});
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
