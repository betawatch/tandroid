// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xya extends View {
    public final lza a;
    public final ImageReceiver b;
    public final Drawable c;

    public xya(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        lza lzaVar = new lza(this, starGift, 60, 0.27f);
        this.a = lzaVar;
        lzaVar.L = (byte) 3;
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(30.0f));
        imageReceiver.U(tLObject, bc0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        cub.x(this, mutate, etb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(gl.M(-12.0f), gl.M(-12.0f), gl.M(12.0f), gl.M(12.0f));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (gl.M(156.0f) / 2);
        int height = (getHeight() / 2) - gl.M(30.0f);
        int M = gl.M(60.0f) + width;
        int M2 = gl.M(60.0f) + height;
        lza lzaVar = this.a;
        lzaVar.setBounds(width, height, M, M2);
        lzaVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = gl.M(60.0f);
        float M4 = gl.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(gl.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(100.0f), TLObject.FLAG_30));
    }
}
