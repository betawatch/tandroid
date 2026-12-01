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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vj1 extends FrameLayout {
    public final ysb a;
    public final fm b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public vj1(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        LinearLayout i = mm9.i(context, 1);
        addView(i, uxe.d(-1, -2.0f, nr7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        aub.X(textView, ctb.G6, ysbVar);
        i.addView(textView, uxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        aub.X(textView2, ctb.y6, ysbVar);
        i.addView(textView2, uxe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        fm fmVar = new fm(context);
        this.b = fmVar;
        fmVar.setTypeface(gl.o());
        fmVar.setTextSize(1, 13.0f);
        addView(fmVar, uxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            ysb ysbVar = this.a;
            Paint e = ysbVar != null ? ysbVar.e("paintDivider") : ctb.j0;
            if (e != null) {
                canvas.drawLine(ve6.a0 ? 0.0f : gl.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(17.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
