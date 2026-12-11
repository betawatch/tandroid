// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y96 extends FrameLayout {
    public final ImageView a;
    public final kua b;
    public final sp0 c;
    public final kua d;
    public x96 e;
    public w96 f;

    public y96(da6 da6Var, Context context, ewb ewbVar) {
        super(context);
        int i = da6.N2;
        int i2 = da6Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        hxb.s(imageView, jwb.Ak, ewbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        kuaVar.setWidthWrapContent(true);
        hxb.W(kuaVar, jwb.j5, ewbVar);
        kuaVar.setTextSize(14);
        boolean z = jh6.a0;
        addView(kuaVar, b1f.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        kua kuaVar2 = new kua(context);
        this.d = kuaVar2;
        kuaVar2.setTextColor(-1);
        kuaVar2.setWidthWrapContent(true);
        kuaVar2.setTypeface(am.o());
        kuaVar2.setTextSize(14);
        sp0 sp0Var = new sp0(this, context, ewbVar);
        this.c = sp0Var;
        sp0Var.setWillNotDraw(false);
        sp0Var.addView(kuaVar2, b1f.e(-2, -2, 17));
        addView(sp0Var, b1f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}
