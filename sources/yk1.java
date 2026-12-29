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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yk1 extends FrameLayout {
    public final ule a;
    public final mn b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public yk1(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        LinearLayout j = y69.j(context, 1);
        addView(j, euh.d(-1, -2.0f, ex7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        ane.X(textView, yle.A6, uleVar);
        j.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        ane.X(textView2, yle.s6, uleVar);
        j.addView(textView2, euh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        mn mnVar = new mn(context);
        this.b = mnVar;
        mnVar.setTypeface(nm.o());
        mnVar.setTextSize(1, 13.0f);
        addView(mnVar, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            ule uleVar = this.a;
            Paint c = uleVar != null ? uleVar.c("paintDivider") : yle.h0;
            if (c != null) {
                canvas.drawLine(fj6.a0 ? 0.0f : nm.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(17.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
