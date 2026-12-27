// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class x41 extends l41 {
    public final tj9 a;
    public TextView b;
    public int c;

    public x41(Context context, krd krdVar) {
        super(context, krdVar);
        tj9 tj9Var = new tj9(context);
        this.a = tj9Var;
        tj9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(tj9Var, tzg.h(56.0f, 48.0f, 8388627));
        w41 w41Var = new w41(context, null, (byte) 0);
        w41Var.setDisablePaddingsOffset(true);
        this.b = w41Var;
        e38.i(w41Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        addView(this.b, tzg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        qsd.G(this.b, ord.pj, krdVar);
        setTextColor(getThemedColor(ord.qj));
        setBackground(getThemedColor(ord.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        tj9 tj9Var = this.a;
        tj9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            tj9Var.h(this.c, str);
        }
    }

    @Override // u41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void h(int i, String... strArr) {
        g(i, 32, 32, strArr);
    }

    public final void i(TLRPC.Document document, String... strArr) {
        tj9 tj9Var = this.a;
        tj9Var.setAutoRepeat(true);
        tj9Var.g(36, 36, document);
        for (String str : strArr) {
            tj9Var.h(this.c, str);
        }
    }

    @Override // u41
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(tzg.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public x41(int i, int i2, krd krdVar, Context context) {
        this(context, krdVar);
        setBackground(i);
        setTextColor(i2);
    }
}
