// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y63 extends FrameLayout {
    public final i5b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public y63(int i, krd krdVar, Context context) {
        super(context);
        this.d = i;
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setTextSize(16);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        int i2 = ord.i6;
        qsd.W(i5bVar, i2, krdVar);
        i5bVar.setTag(Integer.valueOf(i2));
        addView(i5bVar);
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
            canvas.drawLine(an.M(this.d), getMeasuredHeight() - 1, an.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), ord.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        i5b i5bVar = this.a;
        int textHeight = ((i4 - i2) - i5bVar.getTextHeight()) / 2;
        boolean z2 = qo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - i5bVar.getMeasuredWidth()) - an.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = an.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        i5bVar.layout(M, textHeight, i5bVar.getMeasuredWidth() + M, i5bVar.getMeasuredHeight() + textHeight);
        int M2 = !qo6.a0 ? (an.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - an.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = an.a;
        this.a.measure(g19.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, an.M(50.0f));
    }
}
