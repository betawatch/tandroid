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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w05 extends LinearLayout {
    public final r05 a;
    public final mf0 b;
    public final y05 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final /* synthetic */ z05 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w05(z05 z05Var, Context context) {
        super(context);
        this.h = z05Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = z05.N1;
        ayb aybVar = z05Var.H0;
        int i = z05Var.x1;
        r05 r05Var = new r05(context, aybVar);
        this.a = r05Var;
        addView(r05Var, j3f.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        byte b = z05Var.h1;
        int i2 = b == 3 ? 24 : 28;
        frameLayout.addView(mf0Var, j3f.e(i2, i2, 17));
        y05 y05Var = new y05(context);
        this.c = y05Var;
        frameLayout.addView(y05Var, j3f.e(24, 24, 17));
        if (b == 3) {
            mf0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, j3f.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(bm.o());
        }
        addView(textView, j3f.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView2.setBackground(eyb.Y(bm.M(7.0f), eyb.p1(0.1f, -14509328)));
        addView(textView2, j3f.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), j3f.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(i);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(R.drawable.mini_gram_14_color).mutate();
        mutate.setBounds(0, 0, bm.M(13.0f), bm.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(bm.M(3.0f));
        addView(textView3, j3f.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
