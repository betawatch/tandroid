// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ve2 extends bf0 {
    Path H;
    public final /* synthetic */ swa I;
    public final /* synthetic */ we2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve2(we2 we2Var, Context context, swa swaVar) {
        super(context);
        this.J = we2Var;
        this.I = swaVar;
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
            swa swaVar = this.I;
            swaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            swaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            swaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
