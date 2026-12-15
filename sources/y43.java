// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y43 extends FrameLayout {
    public final wva a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public y43(int i, ayb aybVar, Context context) {
        super(context);
        this.d = i;
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        wvaVar.setTextSize(16);
        wvaVar.setGravity(ii6.a0 ? 5 : 3);
        int i2 = eyb.i6;
        gzb.W(wvaVar, i2, aybVar);
        wvaVar.setTag(Integer.valueOf(i2));
        addView(wvaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            canvas.drawLine(bm.M(this.d), getMeasuredHeight() - 1, bm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), eyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        wva wvaVar = this.a;
        int textHeight = ((i4 - i2) - wvaVar.getTextHeight()) / 2;
        boolean z2 = ii6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - wvaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        wvaVar.layout(M, textHeight, wvaVar.getMeasuredWidth() + M, wvaVar.getMeasuredHeight() + textHeight);
        int M2 = !ii6.a0 ? (bm.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - bm.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(dt8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
