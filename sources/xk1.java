// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xk1 extends FrameLayout {
    public final wie a;
    public final mn b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public xk1(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        LinearLayout j = g59.j(context, 1);
        addView(j, nqh.d(-1, -2.0f, yv7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        cke.X(textView, aje.A6, wieVar);
        j.addView(textView, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        cke.X(textView2, aje.s6, wieVar);
        j.addView(textView2, nqh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        mn mnVar = new mn(context);
        this.b = mnVar;
        mnVar.setTypeface(nm.o());
        mnVar.setTextSize(1, 13.0f);
        addView(mnVar, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.e = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            wie wieVar = this.a;
            Paint c = wieVar != null ? wieVar.c("paintDivider") : aje.h0;
            if (c != null) {
                canvas.drawLine(ki6.a0 ? 0.0f : nm.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(17.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
