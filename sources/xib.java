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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class xib extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final yg0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final vj6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public xib(int i, h8c h8cVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        fb1 fb1Var = new fb1(this, context, h8cVar);
        addView(fb1Var, mgf.p(72, -1, 0.0f, j38.z1));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setRoundRadius(cn.M(46.0f));
        fb1Var.addView(yg0Var, mgf.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new le0((h8c) null);
        yg0 yg0Var2 = new yg0(context);
        this.c = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(46.0f));
        fb1Var.addView(yg0Var2, mgf.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, mgf.p(-2, -1, 1.0f, j38.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(cn.o());
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = mgf.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        vj6 vj6Var = new vj6(context, null);
        this.n = vj6Var;
        n9c.X(vj6Var, i2, h8cVar);
        vj6Var.setTextSize(1, 13.0f);
        vj6Var.setEllipsize(truncateAt);
        vj6Var.setSingleLine(true);
        linearLayout.addView(vj6Var, mgf.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        n9c.X(textView2, l8c.t6, h8cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, mgf.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, mgf.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = y50.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, cn.M(21.0f), cn.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        pr2 pr2Var = new pr2(0, y50.e(context, R.drawable.mini_gram_72));
        pr2Var.d = false;
        pr2Var.c(cn.M(18.0f));
        pr2Var.s = cn.M(0.5f);
        spannableString2.setSpan(pr2Var, 0, spannableString2.length(), 33);
    }

    public static sr2 a(int i, String str) {
        if (i != 44) {
            return csa.a(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        sr2 sr2Var = (sr2) hashMap.get(str);
        if (sr2Var != null) {
            return sr2Var;
        }
        HashMap hashMap2 = I;
        sr2 a = csa.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawRect(xo6.a0 ? 0.0f : cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(72.0f) : 0), getMeasuredHeight(), l8c.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}
