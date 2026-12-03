// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vb4 extends ViewGroup implements zr7 {
    public static final /* synthetic */ int e = 0;
    public final rtb a;
    public final TextView b;
    public final int c;
    public ArrayList d;

    public vb4(int i, rtb rtbVar, Context context) {
        super(context);
        this.a = rtbVar;
        this.c = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setText(of6.M0(2131747978, null));
        textView.setTextSize(13.0f);
        textView.setTypeface(ol.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        uub.X(textView, wtb.G6, rtbVar);
        addView(textView);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        for (int i3 = 1; i3 < getChildCount(); i3++) {
            getChildAt(i3).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ds7.e().n(this, ds7.l4);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(ol.M(14.0f), getHeight() - 1, getWidth() - ol.M(14.0f), getHeight() - 1, wtb.j0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        this.b.layout(ol.M(14.0f), ol.M(11.0f), getWidth() - ol.M(14.0f), ol.M(31.0f));
        int width = getWidth() - ol.M(28.0f);
        int childCount = getChildCount();
        int M = ol.M(36.0f);
        for (int i6 = 1; i6 < childCount; i6 = i5) {
            int i7 = 0;
            i5 = i6;
            while (i5 < childCount) {
                int measuredWidth = getChildAt(i5).getMeasuredWidth();
                if (i7 != 0) {
                    measuredWidth = cn9.w(5.0f, i7, measuredWidth);
                }
                if (i7 > 0 && measuredWidth > width) {
                    break;
                }
                i5++;
                i7 = measuredWidth;
            }
            int width2 = (getWidth() - i7) / 2;
            for (int i8 = i6; i8 < i5; i8++) {
                View childAt = getChildAt(of6.a0 ? ((i6 + i5) - 1) - i8 : i8);
                childAt.layout(width2, M, childAt.getMeasuredWidth() + width2, ol.M(28.0f) + M);
                width2 = cn9.w(5.0f, childAt.getMeasuredWidth(), width2);
            }
            M += ol.M(34.0f);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - ol.M(28.0f);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        int M2 = ol.M(36.0f);
        int i3 = 0;
        for (int i4 = 1; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(28.0f), TLObject.FLAG_30));
            if (i3 > 0 && childAt.getMeasuredWidth() + i3 > M) {
                M2 = ol.M(34.0f) + M2;
                i3 = 0;
            }
            i3 = cn9.w(5.0f, childAt.getMeasuredWidth(), i3);
        }
        setMeasuredDimension(size, ol.M(13.0f) + M2 + (getChildCount() > 1 ? ol.M(28.0f) : 0));
    }
}
