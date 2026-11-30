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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wla extends FrameLayout implements qrb {
    public final trb a;
    public final qy8 b;
    public final View c;

    public wla(int i, Context context, boolean z, trb trbVar, q0a q0aVar) {
        super(context);
        this.a = trbVar;
        qy8 qy8Var = new qy8(context, trbVar);
        this.b = qy8Var;
        int i2 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i2, trbVar), 2, -1);
        rsb M = vsb.M(i2);
        qy8Var.setBackground(f0);
        vsb.j(qy8Var, f0, null, M, trbVar);
        addView(qy8Var, rwe.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = xrb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{xrb.p1(0.4f, xrb.v0(i3, trbVar)), xrb.v0(i3, trbVar)}));
        addView(view, rwe.c(60.0f, -1));
        d51 d51Var = new d51(trbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) xd6.M0(z ? 2131748075 : 2131748073, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new gn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        d51Var.i(spannableStringBuilder, false, true);
        addView(d51Var, rwe.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        d51Var.setOnClickListener(new cr8(q0aVar, (byte) 26));
        v86 v86Var = new v86(context, trbVar);
        v86Var.setTextSize(1, 13.0f);
        v86Var.setTextAlignment(4);
        v86Var.setGravity(17);
        vsb.X(v86Var, xrb.G6, trbVar);
        vsb.G(v86Var, xrb.n6, trbVar);
        v86Var.setLineSpacing(hl.M(3.0f), 1.0f);
        SpannableStringBuilder O2 = hl.O2(xd6.M0(z ? 2131748074 : 2131748072, null), -1, 2, new q0a(q0aVar, (byte) 25), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(ef7.s1(i).l4.a2.f()));
        spannableString2.setSpan(new xbc(hl.o()), 0, spannableString2.length(), 33);
        v86Var.setText(hl.H2(O2, spannableString2, "%s"));
        addView(v86Var, rwe.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(145.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        trb trbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = xrb.d6;
                    gradientDrawable.setColors(new int[]{xrb.p1(0.4f, xrb.v0(i, trbVar)), xrb.v0(i, trbVar)});
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
