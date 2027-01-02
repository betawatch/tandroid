// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yg3 extends dn {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yg3(Drawable drawable, int i, int i2, byte b) {
        super(i, i2, drawable);
        this.e = b;
    }

    @Override // dn, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.e) {
            case 0:
                canvas.save();
                canvas.translate(pm.M(-2.0f), pm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                break;
            case 1:
                canvas.save();
                canvas.translate(pm.M(-2.0f), pm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                break;
            default:
                canvas.save();
                canvas.translate(0.0f, pm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                break;
        }
    }
}
