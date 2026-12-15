// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class za6 extends FrameLayout {
    public final ImageView a;
    public final yva b;
    public final sp0 c;
    public final yva d;
    public ya6 e;
    public xa6 f;

    public za6(eb6 eb6Var, Context context, cyb cybVar) {
        super(context);
        int i = eb6.N2;
        int i2 = eb6Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        izb.s(imageView, gyb.uk, cybVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        yvaVar.setWidthWrapContent(true);
        izb.W(yvaVar, gyb.d5, cybVar);
        yvaVar.setTextSize(14);
        boolean z = ki6.a0;
        addView(yvaVar, l3f.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        yva yvaVar2 = new yva(context);
        this.d = yvaVar2;
        yvaVar2.setTextColor(-1);
        yvaVar2.setWidthWrapContent(true);
        yvaVar2.setTypeface(bm.o());
        yvaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, cybVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(yvaVar2, l3f.e(-2, -2, 17));
        addView(sp0Var, l3f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}
