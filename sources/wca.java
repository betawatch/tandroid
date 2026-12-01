// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wca extends LinearLayout {
    public final vqa a;
    public final TextView b;
    public final TextView c;

    public wca(Context context, ysb ysbVar) {
        super(context);
        setLayoutParams(new kc9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = gl.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        vqa vqaVar = new vqa(context);
        this.a = vqaVar;
        addView(vqaVar, uxe.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = ctb.E8;
        aub.X(textView, i2, ysbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        aub.Y(textView2, aub.g(i2, nr7.m1), ysbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
