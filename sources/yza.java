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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yza extends FrameLayout implements w6c {
    public final z6c a;
    public final ub9 b;
    public final View c;

    public yza(int i, Context context, boolean z, z6c z6cVar, kia kiaVar) {
        super(context);
        this.a = z6cVar;
        ub9 ub9Var = new ub9(context, z6cVar);
        ub9Var.I0 = true;
        this.b = ub9Var;
        int i2 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i2, z6cVar), 2, -1);
        b8c M = f8c.M(i2);
        ub9Var.setBackground(d0);
        f8c.j(ub9Var, d0, null, M, z6cVar);
        addView(ub9Var, eff.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = d7c.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{d7c.q1(0.4f, d7c.u0(i3, z6cVar)), d7c.u0(i3, z6cVar)}));
        addView(view, eff.c(60.0f, -1));
        d81 d81Var = new d81(z6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) uo6.M0(z ? 2131747963 : 2131747961, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new nr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        d81Var.i(spannableStringBuilder, false, true);
        addView(d81Var, eff.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        d81Var.setOnClickListener(new usa(kiaVar, (byte) 3));
        tj6 tj6Var = new tj6(context, z6cVar);
        tj6Var.setTextSize(1, 13.0f);
        tj6Var.setTextAlignment(4);
        tj6Var.setGravity(17);
        f8c.X(tj6Var, d7c.A6, z6cVar);
        f8c.G(tj6Var, d7c.h6, z6cVar);
        tj6Var.setLineSpacing(cn.M(3.0f), 1.0f);
        SpannableStringBuilder R2 = cn.R2(uo6.M0(z ? 2131747962 : 2131747960, null), -1, 2, new kia(kiaVar, (byte) 21), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(cq7.w1(i).r4.g2.f()));
        spannableString2.setSpan(new vrc(cn.o()), 0, spannableString2.length(), 33);
        tj6Var.setText(cn.K2(R2, spannableString2, "%s"));
        addView(tj6Var, eff.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(145.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        z6c z6cVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = d7c.X5;
                    gradientDrawable.setColors(new int[]{d7c.q1(0.4f, d7c.u0(i, z6cVar)), d7c.u0(i, z6cVar)});
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
