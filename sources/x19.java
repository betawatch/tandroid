// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y19 b;

    public /* synthetic */ x19(y19 y19Var, byte b) {
        this.a = b;
        this.b = y19Var;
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
        t39[] t39VarArr;
        byte b2 = this.a;
        y19 y19Var = this.b;
        switch (b2) {
            case 0:
                synchronized (y19Var.b) {
                    t39[] t39VarArr2 = y19Var.c;
                    t39 t39Var = t39VarArr2[0];
                    t39[] t39VarArr3 = y19Var.d;
                    b = 2;
                    t39VarArr = new t39[]{t39Var, t39VarArr3[0], t39VarArr2[1], t39VarArr3[1], t39VarArr2[2], t39VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    t39 t39Var2 = t39VarArr[i];
                    t39 t39Var3 = t39VarArr[i + 1];
                    if (t39Var2 != null && !t39Var2.c && t39Var2.f) {
                        t39Var2.e = true;
                        if (t39Var3 != null) {
                            Bitmap bitmap = t39Var3.b;
                            if (!t39Var3.d) {
                                if (bitmap.getWidth() == t39Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (t39Var3 != null) {
                            t39Var3.a();
                        }
                        t39Var3 = new t39();
                        Bitmap createBitmap = Bitmap.createBitmap(t39Var2.b.getWidth(), t39Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        t39Var3.b = createBitmap;
                        t39Var3.a = new Canvas(createBitmap);
                        synchronized (y19Var.b) {
                            t39[] t39VarArr4 = y19Var.d;
                            int i2 = 0;
                            while (true) {
                                t39[] t39VarArr5 = y19Var.c;
                                if (i2 >= t39VarArr5.length) {
                                    i2 = 0;
                                } else if (t39VarArr5[i2] != t39Var2) {
                                    i2++;
                                }
                            }
                            t39VarArr4[i2] = t39Var3;
                        }
                        Bitmap bitmap2 = t39Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / ov7.J2));
                        synchronized (y19Var.b) {
                            if (!t39Var3.d) {
                                t39Var3.f = false;
                                t39Var3.b.eraseColor(0);
                            }
                            t39Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            t39Var3.f = true;
                            Bitmap bitmap3 = t39Var3.b;
                            int i3 = 0;
                            while (true) {
                                t39[] t39VarArr6 = y19Var.c;
                                if (i3 >= t39VarArr6.length) {
                                    i3 = 0;
                                } else if (t39VarArr6[i3] != t39Var2) {
                                    i3++;
                                }
                            }
                            y19Var.a(i3, bitmap3);
                        }
                        if (!t39Var2.d) {
                            t39Var2.f = false;
                            t39Var2.b.eraseColor(0);
                        }
                        t39Var2.e = false;
                        if (!t39Var2.d && t39Var2.c) {
                            t39Var2.d = true;
                            t39Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && y19Var.e && y19Var.h != null) {
                    y19Var.postInvalidateOnAnimation();
                }
                if (y19Var.e && (y19Var.G || y19Var.I)) {
                    bm.f3(new x19(y19Var, b));
                    return;
                } else {
                    y19Var.e = false;
                    return;
                }
            case 1:
                y19Var.I = true;
                y19Var.postInvalidateOnAnimation();
                return;
            default:
                y19Var.b();
                u39.a.postRunnable(y19Var.s);
                return;
        }
    }
}
