// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w89 b;

    public /* synthetic */ v89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r2.getHeight() == r4.b.getHeight()) goto L41;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        ra9[] ra9VarArr;
        byte b2 = this.a;
        w89 w89Var = this.b;
        switch (b2) {
            case 0:
                synchronized (w89Var.b) {
                    ra9[] ra9VarArr2 = w89Var.c;
                    ra9 ra9Var = ra9VarArr2[0];
                    ra9[] ra9VarArr3 = w89Var.d;
                    b = 2;
                    ra9VarArr = new ra9[]{ra9Var, ra9VarArr3[0], ra9VarArr2[1], ra9VarArr3[1], ra9VarArr2[2], ra9VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    ra9 ra9Var2 = ra9VarArr[i];
                    ra9 ra9Var3 = ra9VarArr[i + 1];
                    if (ra9Var2 != null && !ra9Var2.c && ra9Var2.f) {
                        ra9Var2.e = true;
                        if (ra9Var3 != null) {
                            Bitmap bitmap = ra9Var3.b;
                            if (!ra9Var3.d) {
                                if (bitmap.getWidth() == ra9Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (ra9Var3 != null) {
                            ra9Var3.a();
                        }
                        ra9Var3 = new ra9();
                        Bitmap createBitmap = Bitmap.createBitmap(ra9Var2.b.getWidth(), ra9Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        ra9Var3.b = createBitmap;
                        ra9Var3.a = new Canvas(createBitmap);
                        synchronized (w89Var.b) {
                            ra9[] ra9VarArr4 = w89Var.d;
                            int i2 = 0;
                            while (true) {
                                ra9[] ra9VarArr5 = w89Var.c;
                                if (i2 >= ra9VarArr5.length) {
                                    i2 = 0;
                                } else if (ra9VarArr5[i2] != ra9Var2) {
                                    i2++;
                                }
                            }
                            ra9VarArr4[i2] = ra9Var3;
                        }
                        Bitmap bitmap2 = ra9Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / v18.J2));
                        synchronized (w89Var.b) {
                            if (!ra9Var3.d) {
                                ra9Var3.f = false;
                                ra9Var3.b.eraseColor(0);
                            }
                            ra9Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            ra9Var3.f = true;
                            Bitmap bitmap3 = ra9Var3.b;
                            int i3 = 0;
                            while (true) {
                                ra9[] ra9VarArr6 = w89Var.c;
                                if (i3 >= ra9VarArr6.length) {
                                    i3 = 0;
                                } else if (ra9VarArr6[i3] != ra9Var2) {
                                    i3++;
                                }
                            }
                            w89Var.a(i3, bitmap3);
                        }
                        if (!ra9Var2.d) {
                            ra9Var2.f = false;
                            ra9Var2.b.eraseColor(0);
                        }
                        ra9Var2.e = false;
                        if (!ra9Var2.d && ra9Var2.c) {
                            ra9Var2.d = true;
                            ra9Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && w89Var.e && w89Var.h != null) {
                    w89Var.postInvalidateOnAnimation();
                }
                if (w89Var.e && (w89Var.J || w89Var.L)) {
                    cm.f3(new v89(w89Var, b));
                    return;
                } else {
                    w89Var.e = false;
                    return;
                }
            case 1:
                w89Var.L = true;
                w89Var.postInvalidateOnAnimation();
                return;
            default:
                w89Var.b();
                sa9.a.postRunnable(w89Var.s);
                return;
        }
    }
}
