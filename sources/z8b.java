// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a9b b;
    public final /* synthetic */ int c;

    public /* synthetic */ z8b(a9b a9bVar, int i, byte b) {
        this.a = b;
        this.b = a9bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        a9b a9bVar = this.b;
        switch (b) {
            case 0:
                int i2 = a9bVar.k;
                e6b[] e6bVarArr = a9bVar.c;
                if (e6bVarArr[i] == null) {
                    e6bVarArr[i] = new e6b(i2);
                }
                Bitmap bitmap = a9bVar.e;
                if (bitmap == null) {
                    a9bVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    a9bVar.f = new Canvas(a9bVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                a9bVar.a(a9bVar.f);
                Utilities.copyBitmaps(a9bVar.e, (Bitmap) e6bVarArr[i].b);
                cn.g3(new z8b(a9bVar, i, (byte) 1));
                break;
            default:
                a9bVar.d = i;
                a9bVar.g.setShader((BitmapShader) a9bVar.c[i].c);
                a9bVar.j = false;
                break;
        }
    }
}
