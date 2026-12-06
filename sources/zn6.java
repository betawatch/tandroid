// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class zn6 extends FrameLayout {
    public final tta a;
    public final tta b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final nvb h;

    public zn6(Context context, nvb nvbVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = nvbVar;
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        qwb.W(ttaVar, svb.G6, nvbVar);
        ttaVar.setTextSize(16);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        addView(ttaVar);
        tta ttaVar2 = new tta(context);
        this.b = ttaVar2;
        qwb.W(ttaVar2, svb.I6, nvbVar);
        ttaVar2.setTextSize(16);
        ttaVar2.setGravity(fg6.a0 ? 3 : 5);
        addView(ttaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.m6, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        tta ttaVar = this.a;
        nvb nvbVar = this.h;
        qwb.W(ttaVar, i2, nvbVar);
        ttaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        qwb.s(imageView, i, nvbVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = ul.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return ul.M(56.0f);
    }

    public tta getTextView() {
        return this.a;
    }

    public tta getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            nvb nvbVar = this.h;
            if (i != 0) {
                svb.k0.setColor(svb.w0(i, nvbVar));
            }
            canvas.drawLine(ul.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? svb.k0 : svb.V0("paintDivider", nvbVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        tta ttaVar = this.b;
        int textHeight = (i5 - ttaVar.getTextHeight()) / 2;
        int M = fg6.a0 ? ul.M(24.0f) : 0;
        ttaVar.layout(M, textHeight, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight);
        tta ttaVar2 = this.a;
        int textHeight2 = (i5 - ttaVar2.getTextHeight()) / 2;
        int M2 = !fg6.a0 ? ul.M(this.f) : ul.M(24.0f);
        ttaVar2.layout(M2, textHeight2, ttaVar2.getMeasuredWidth() + M2, ttaVar2.getMeasuredHeight() + textHeight2);
        int M3 = ul.M(9.0f);
        boolean z2 = fg6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? ul.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - ul.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(48.0f);
        this.b.measure(er8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        this.a.measure(er8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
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
