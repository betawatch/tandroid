// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w1b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final rb0 b;
    public final de0 c;
    public final de0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final s76 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public w1b(int i, kqb kqbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        c81 c81Var = new c81(this, context, kqbVar);
        addView(c81Var, que.p(72, -1, 0.0f, ep7.z1));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setRoundRadius(gl.M(46.0f));
        c81Var.addView(de0Var, que.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new rb0((kqb) null);
        de0 de0Var2 = new de0(context);
        this.c = de0Var2;
        de0Var2.setRoundRadius(gl.M(46.0f));
        c81Var.addView(de0Var2, que.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, que.p(-2, -1, 1.0f, ep7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(gl.o());
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = que.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        s76 s76Var = new s76(context, null);
        this.n = s76Var;
        nrb.X(s76Var, i2, kqbVar);
        s76Var.setTextSize(1, 13.0f);
        s76Var.setEllipsize(truncateAt);
        s76Var.setSingleLine(true);
        linearLayout.addView(s76Var, que.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        nrb.X(textView2, pqb.z6, kqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, que.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, que.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = b00.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, gl.M(21.0f), gl.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        fn2 fn2Var = new fn2(0, b00.e(context, R.drawable.mini_gram_72));
        fn2Var.d = false;
        fn2Var.c(gl.M(18.0f));
        fn2Var.s = gl.M(0.5f);
        spannableString2.setSpan(fn2Var, 0, spannableString2.length(), 33);
    }

    public static in2 a(int i, String str) {
        if (i != 44) {
            return tba.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        in2 in2Var = (in2) hashMap.get(str);
        if (in2Var != null) {
            return in2Var;
        }
        HashMap hashMap2 = F;
        in2 a = tba.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(sc6.a0 ? 0.0f : gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(72.0f) : 0), getMeasuredHeight(), pqb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}
