// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wb4 extends ViewGroup implements as7 {
    public static final /* synthetic */ int e = 0;
    public final stb a;
    public final TextView b;
    public final int c;
    public ArrayList d;

    public wb4(int i, stb stbVar, Context context) {
        super(context);
        this.a = stbVar;
        this.c = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setText(qf6.M0(2131747978, null));
        textView.setTextSize(13.0f);
        textView.setTypeface(pl.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        uub.X(textView, wtb.G6, stbVar);
        addView(textView);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        for (int i3 = 1; i3 < getChildCount(); i3++) {
            getChildAt(i3).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        es7.e().n(this, es7.l4);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(pl.M(14.0f), getHeight() - 1, getWidth() - pl.M(14.0f), getHeight() - 1, wtb.j0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        this.b.layout(pl.M(14.0f), pl.M(11.0f), getWidth() - pl.M(14.0f), pl.M(31.0f));
        int width = getWidth() - pl.M(28.0f);
        int childCount = getChildCount();
        int M = pl.M(36.0f);
        for (int i6 = 1; i6 < childCount; i6 = i5) {
            int i7 = 0;
            i5 = i6;
            while (i5 < childCount) {
                int measuredWidth = getChildAt(i5).getMeasuredWidth();
                if (i7 != 0) {
                    measuredWidth = ep9.v(5.0f, i7, measuredWidth);
                }
                if (i7 > 0 && measuredWidth > width) {
                    break;
                }
                i5++;
                i7 = measuredWidth;
            }
            int width2 = (getWidth() - i7) / 2;
            for (int i8 = i6; i8 < i5; i8++) {
                View childAt = getChildAt(qf6.a0 ? ((i6 + i5) - 1) - i8 : i8);
                childAt.layout(width2, M, childAt.getMeasuredWidth() + width2, pl.M(28.0f) + M);
                width2 = ep9.v(5.0f, childAt.getMeasuredWidth(), width2);
            }
            M += pl.M(34.0f);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - pl.M(28.0f);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        int M2 = pl.M(36.0f);
        int i3 = 0;
        for (int i4 = 1; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), TLObject.FLAG_30));
            if (i3 > 0 && childAt.getMeasuredWidth() + i3 > M) {
                M2 = pl.M(34.0f) + M2;
                i3 = 0;
            }
            i3 = ep9.v(5.0f, childAt.getMeasuredWidth(), i3);
        }
        setMeasuredDimension(size, pl.M(13.0f) + M2 + (getChildCount() > 1 ? pl.M(28.0f) : 0));
    }
}
