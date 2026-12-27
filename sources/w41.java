// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class w41 extends k41 {
    public final ti9 a;
    public TextView b;
    public int c;

    public w41(Context context, bqd bqdVar) {
        super(context, bqdVar);
        ti9 ti9Var = new ti9(context);
        this.a = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ti9Var, hyg.h(56.0f, 48.0f, 8388627));
        v41 v41Var = new v41(context, null, (byte) 0);
        v41Var.setDisablePaddingsOffset(true);
        this.b = v41Var;
        q28.i(v41Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        addView(this.b, hyg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        hrd.G(this.b, fqd.pj, bqdVar);
        setTextColor(getThemedColor(fqd.qj));
        setBackground(getThemedColor(fqd.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        ti9 ti9Var = this.a;
        ti9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            ti9Var.h(this.c, str);
        }
    }

    @Override // t41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void h(int i, String... strArr) {
        g(i, 32, 32, strArr);
    }

    public final void i(TLRPC.Document document, String... strArr) {
        ti9 ti9Var = this.a;
        ti9Var.setAutoRepeat(true);
        ti9Var.g(36, 36, document);
        for (String str : strArr) {
            ti9Var.h(this.c, str);
        }
    }

    @Override // t41
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(hyg.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public w41(int i, int i2, bqd bqdVar, Context context) {
        this(context, bqdVar);
        setBackground(i);
        setTextColor(i2);
    }
}
