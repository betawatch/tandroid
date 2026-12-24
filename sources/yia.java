// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yia extends LinearLayout {
    public final oxa a;
    public final TextView b;
    public final TextView c;

    public yia(Context context, k0c k0cVar) {
        super(context);
        setLayoutParams(new oi9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = bm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        oxa oxaVar = new oxa(context);
        this.a = oxaVar;
        addView(oxaVar, n6f.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n6f.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = p0c.y8;
        r1c.X(textView, i2, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        r1c.Y(textView2, r1c.g(i2, xw7.m1), k0cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
