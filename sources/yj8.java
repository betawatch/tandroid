// default package

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yj8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final yg0 d;

    public yj8(Context context) {
        super(context);
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.getImageReceiver().p0(cn.M(8.0f));
        addView(yg0Var, mgf.d(100, 100.0f, xo6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = l8c.A6;
        n9c.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(cn.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z = xo6.a0;
        addView(textView, mgf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        n9c.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z2 = xo6.a0;
        addView(textView2, mgf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        n9c.X(textView3, l8c.t6, null);
        j19.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z3 = xo6.a0;
        addView(textView3, mgf.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, TLRPC.WebDocument webDocument, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (cn.S1()) {
            min = cn.S0();
        } else {
            Point point = cn.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - cn.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        yg0 yg0Var = this.d;
        if (webDocument == null || !webDocument.mime_type.startsWith("image/")) {
            textView.setLayoutParams(mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            yg0Var.setVisibility(8);
            return;
        }
        boolean z = xo6.a0;
        textView.setLayoutParams(mgf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = xo6.a0;
        textView2.setLayoutParams(mgf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = xo6.a0;
        textView3.setLayoutParams(mgf.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        yg0Var.setVisibility(0);
        Locale locale = Locale.US;
        yg0Var.getImageReceiver().Y(xz5.p(kld.c(webDocument)), rl4.o(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(TLRPC.PaymentReceipt paymentReceipt, String str) {
        a(paymentReceipt.title, paymentReceipt.description, paymentReceipt.photo, str, paymentReceipt);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        yj8 yj8Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), TLObject.FLAG_30);
            yj8Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            yj8Var = this;
            i3 = i;
            yj8Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) yj8Var.c.getLayoutParams()).topMargin = cn.M(3.0f) + textView.getMeasuredHeight() + cn.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
