// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class zp6 extends FrameLayout {
    public final sva a;
    public final sva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final rxb h;

    public zp6(Context context, rxb rxbVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = rxbVar;
        sva svaVar = new sva(context);
        this.a = svaVar;
        xyb.W(svaVar, vxb.A6, rxbVar);
        svaVar.setTextSize(16);
        svaVar.setGravity(fi6.a0 ? 5 : 3);
        addView(svaVar);
        sva svaVar2 = new sva(context);
        this.b = svaVar2;
        xyb.W(svaVar2, vxb.C6, rxbVar);
        svaVar2.setTextSize(16);
        svaVar2.setGravity(fi6.a0 ? 3 : 5);
        addView(svaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.g6, rxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        sva svaVar = this.a;
        rxb rxbVar = this.h;
        xyb.W(svaVar, i2, rxbVar);
        svaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        xyb.s(imageView, i, rxbVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = bm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return bm.M(56.0f);
    }

    public sva getTextView() {
        return this.a;
    }

    public sva getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            rxb rxbVar = this.h;
            if (i != 0) {
                vxb.i0.setColor(vxb.u0(i, rxbVar));
            }
            canvas.drawLine(bm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? vxb.i0 : vxb.T0(rxbVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        sva svaVar = this.b;
        int textHeight = (i5 - svaVar.getTextHeight()) / 2;
        int M = fi6.a0 ? bm.M(24.0f) : 0;
        svaVar.layout(M, textHeight, svaVar.getMeasuredWidth() + M, svaVar.getMeasuredHeight() + textHeight);
        sva svaVar2 = this.a;
        int textHeight2 = (i5 - svaVar2.getTextHeight()) / 2;
        int M2 = !fi6.a0 ? bm.M(this.f) : bm.M(24.0f);
        svaVar2.layout(M2, textHeight2, svaVar2.getMeasuredWidth() + M2, svaVar2.getMeasuredHeight() + textHeight2);
        int M3 = bm.M(9.0f);
        boolean z2 = fi6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? bm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(zs8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(zs8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        setMeasuredDimension(size, getFullHeight() + (this.d ? 1 : 0));
    }

    public void setDividerColor(int i) {
        this.e = i;
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setTextLeft(int i) {
        this.f = i;
        requestLayout();
    }
}
