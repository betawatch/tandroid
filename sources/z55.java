// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class z55 extends LinearLayout {
    public final u55 a;
    public final vg0 b;
    public final b65 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final /* synthetic */ c65 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z55(c65 c65Var, Context context) {
        super(context);
        this.h = c65Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        int i = c65.U1;
        bqd bqdVar = c65Var.K0;
        int i2 = c65Var.x1;
        u55 u55Var = new u55(context, bqdVar);
        this.a = u55Var;
        addView(u55Var, hyg.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        byte b = c65Var.k1;
        int i3 = b == 3 ? 24 : 28;
        frameLayout.addView(vg0Var, hyg.e(i3, i3, 17));
        b65 b65Var = new b65(context);
        this.c = b65Var;
        frameLayout.addView(b65Var, hyg.e(24, 24, 17));
        if (b == 3) {
            vg0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, hyg.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(an.o());
        }
        addView(textView, hyg.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        textView2.setBackground(fqd.Z(an.M(7.0f), fqd.q1(0.1f, -14509328)));
        addView(textView2, hyg.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), hyg.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(an.o());
        textView3.setTextColor(i2);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(R.drawable.mini_gram_14_color).mutate();
        mutate.setBounds(0, 0, an.M(13.0f), an.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(an.M(3.0f));
        addView(textView3, hyg.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
