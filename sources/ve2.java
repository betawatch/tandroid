// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ve2 extends af0 {
    Path H;
    public final /* synthetic */ fva I;
    public final /* synthetic */ we2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve2(we2 we2Var, Context context, fva fvaVar) {
        super(context);
        this.J = we2Var;
        this.I = fvaVar;
        this.H = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = ol.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = lo2.o(-1, 82);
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
