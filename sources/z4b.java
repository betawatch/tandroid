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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z4b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final oc0 b;
    public final af0 c;
    public final af0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final ma6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public z4b(int i, rtb rtbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        a91 a91Var = new a91(this, context, rtbVar);
        addView(a91Var, sye.p(72, -1, 0.0f, ds7.z1));
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setRoundRadius(ol.M(46.0f));
        a91Var.addView(af0Var, sye.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new oc0((rtb) null);
        af0 af0Var2 = new af0(context);
        this.c = af0Var2;
        af0Var2.setRoundRadius(ol.M(46.0f));
        a91Var.addView(af0Var2, sye.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, sye.p(-2, -1, 1.0f, ds7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(ol.o());
        int i2 = wtb.G6;
        uub.X(textView, i2, rtbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = sye.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        ma6 ma6Var = new ma6(context, null);
        this.n = ma6Var;
        uub.X(ma6Var, i2, rtbVar);
        ma6Var.setTextSize(1, 13.0f);
        ma6Var.setEllipsize(truncateAt);
        ma6Var.setSingleLine(true);
        linearLayout.addView(ma6Var, sye.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        uub.X(textView2, wtb.z6, rtbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, sye.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(ol.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, sye.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = z00.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, ol.M(21.0f), ol.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        mo2 mo2Var = new mo2(0, z00.e(context, R.drawable.mini_gram_72));
        mo2Var.d = false;
        mo2Var.c(ol.M(18.0f));
        mo2Var.s = ol.M(0.5f);
        spannableString2.setSpan(mo2Var, 0, spannableString2.length(), 33);
    }

    public static po2 a(int i, String str) {
        if (i != 44) {
            return sea.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        po2 po2Var = (po2) hashMap.get(str);
        if (po2Var != null) {
            return po2Var;
        }
        HashMap hashMap2 = F;
        po2 a = sea.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(of6.a0 ? 0.0f : ol.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(72.0f) : 0), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}
