// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xa6 extends FrameLayout {
    public final ImageView a;
    public final wva b;
    public final sp0 c;
    public final wva d;
    public wa6 e;
    public va6 f;

    public xa6(cb6 cb6Var, Context context, ayb aybVar) {
        super(context);
        int i = cb6.N2;
        int i2 = cb6Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        gzb.s(imageView, eyb.uk, aybVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, j3f.d(24, 24.0f, (ii6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.b = wvaVar;
        wvaVar.setWidthWrapContent(true);
        gzb.W(wvaVar, eyb.d5, aybVar);
        wvaVar.setTextSize(14);
        boolean z = ii6.a0;
        addView(wvaVar, j3f.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        wva wvaVar2 = new wva(context);
        this.d = wvaVar2;
        wvaVar2.setTextColor(-1);
        wvaVar2.setWidthWrapContent(true);
        wvaVar2.setTypeface(bm.o());
        wvaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, aybVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(wvaVar2, j3f.e(-2, -2, 17));
        addView(sp0Var, j3f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}
