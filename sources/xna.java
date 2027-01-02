// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yna b;
    public final /* synthetic */ int c;

    public /* synthetic */ xna(yna ynaVar, int i, byte b) {
        this.a = b;
        this.b = ynaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yna ynaVar = this.b;
        switch (b) {
            case 0:
                int i2 = ynaVar.k;
                lq8[] lq8VarArr = ynaVar.c;
                if (lq8VarArr[i] == null) {
                    lq8VarArr[i] = new lq8(i2);
                }
                Bitmap bitmap = ynaVar.e;
                if (bitmap == null) {
                    ynaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    ynaVar.f = new Canvas(ynaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                ynaVar.a(ynaVar.f);
                Utilities.copyBitmaps(ynaVar.e, (Bitmap) lq8VarArr[i].b);
                pm.h3(new xna(ynaVar, i, (byte) 1));
                break;
            default:
                ynaVar.d = i;
                ynaVar.g.setShader((BitmapShader) ynaVar.c[i].c);
                ynaVar.j = false;
                break;
        }
    }
}
