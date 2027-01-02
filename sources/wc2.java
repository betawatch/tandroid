// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wc2 extends vf0 {
    Path K;
    public final /* synthetic */ wna L;
    public final /* synthetic */ xc2 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc2(xc2 xc2Var, Context context, wna wnaVar) {
        super(context);
        this.M = xc2Var;
        this.L = wnaVar;
        this.K = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = pm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = im2.p(-1, 82);
            wna wnaVar = this.L;
            wnaVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            wnaVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            wnaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
