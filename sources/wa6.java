// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wa6 extends FrameLayout {
    public final ImageView a;
    public final vva b;
    public final sp0 c;
    public final vva d;
    public va6 e;
    public ua6 f;

    public wa6(bb6 bb6Var, Context context, yxb yxbVar) {
        super(context);
        int i = bb6.N2;
        int i2 = bb6Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ezb.s(imageView, cyb.uk, yxbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, h3f.d(24, 24.0f, (hi6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.b = vvaVar;
        vvaVar.setWidthWrapContent(true);
        ezb.W(vvaVar, cyb.d5, yxbVar);
        vvaVar.setTextSize(14);
        boolean z = hi6.a0;
        addView(vvaVar, h3f.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        vva vvaVar2 = new vva(context);
        this.d = vvaVar2;
        vvaVar2.setTextColor(-1);
        vvaVar2.setWidthWrapContent(true);
        vvaVar2.setTypeface(bm.o());
        vvaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, yxbVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(vvaVar2, h3f.e(-2, -2, 17));
        addView(sp0Var, h3f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}
