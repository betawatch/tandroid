// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class we2 extends bf0 {
    Path H;
    public final /* synthetic */ fva I;
    public final /* synthetic */ xe2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we2(xe2 xe2Var, Context context, fva fvaVar) {
        super(context);
        this.J = xe2Var;
        this.I = fvaVar;
        this.H = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = pl.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = mo2.o(-1, 82);
            fva fvaVar = this.I;
            fvaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            fvaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            fvaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
