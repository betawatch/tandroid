// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vp6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public vp6(dq6 dq6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        le0 le0Var = new le0((h8c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        le0Var.q(dq6Var.getUserConfig().f());
        imageReceiver.T(dq6Var.getUserConfig().f(), le0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(62.0f);
        int M2 = cn.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = cn.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.p0(M3);
        imageReceiver.h0(cn.M(6.0f), cn.M(6.0f), cn.M(50.0f), cn.M(50.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(85.0f), TLObject.FLAG_30));
    }
}
