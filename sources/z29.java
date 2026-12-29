// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class z29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a39 b;

    public /* synthetic */ z29(a39 a39Var, byte b) {
        this.a = b;
        this.b = a39Var;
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
        z49[] z49VarArr;
        byte b2 = this.a;
        a39 a39Var = this.b;
        switch (b2) {
            case 0:
                synchronized (a39Var.b) {
                    z49[] z49VarArr2 = a39Var.c;
                    z49 z49Var = z49VarArr2[0];
                    z49[] z49VarArr3 = a39Var.d;
                    b = 2;
                    z49VarArr = new z49[]{z49Var, z49VarArr3[0], z49VarArr2[1], z49VarArr3[1], z49VarArr2[2], z49VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    z49 z49Var2 = z49VarArr[i];
                    z49 z49Var3 = z49VarArr[i + 1];
                    if (z49Var2 != null && !z49Var2.c && z49Var2.f) {
                        z49Var2.e = true;
                        if (z49Var3 != null) {
                            Bitmap bitmap = z49Var3.b;
                            if (!z49Var3.d) {
                                if (bitmap.getWidth() == z49Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (z49Var3 != null) {
                            z49Var3.a();
                        }
                        z49Var3 = new z49();
                        Bitmap createBitmap = Bitmap.createBitmap(z49Var2.b.getWidth(), z49Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        z49Var3.b = createBitmap;
                        z49Var3.a = new Canvas(createBitmap);
                        synchronized (a39Var.b) {
                            z49[] z49VarArr4 = a39Var.d;
                            int i2 = 0;
                            while (true) {
                                z49[] z49VarArr5 = a39Var.c;
                                if (i2 >= z49VarArr5.length) {
                                    i2 = 0;
                                } else if (z49VarArr5[i2] != z49Var2) {
                                    i2++;
                                }
                            }
                            z49VarArr4[i2] = z49Var3;
                        }
                        Bitmap bitmap2 = z49Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / ex7.J2));
                        synchronized (a39Var.b) {
                            if (!z49Var3.d) {
                                z49Var3.f = false;
                                z49Var3.b.eraseColor(0);
                            }
                            z49Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            z49Var3.f = true;
                            Bitmap bitmap3 = z49Var3.b;
                            int i3 = 0;
                            while (true) {
                                z49[] z49VarArr6 = a39Var.c;
                                if (i3 >= z49VarArr6.length) {
                                    i3 = 0;
                                } else if (z49VarArr6[i3] != z49Var2) {
                                    i3++;
                                }
                            }
                            a39Var.a(i3, bitmap3);
                        }
                        if (!z49Var2.d) {
                            z49Var2.f = false;
                            z49Var2.b.eraseColor(0);
                        }
                        z49Var2.e = false;
                        if (!z49Var2.d && z49Var2.c) {
                            z49Var2.d = true;
                            z49Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && a39Var.e && a39Var.h != null) {
                    a39Var.postInvalidateOnAnimation();
                }
                if (a39Var.e && (a39Var.J || a39Var.L)) {
                    nm.h3(new z29(a39Var, b));
                    return;
                } else {
                    a39Var.e = false;
                    return;
                }
            case 1:
                a39Var.L = true;
                a39Var.postInvalidateOnAnimation();
                return;
            default:
                a39Var.b();
                a59.a.postRunnable(a39Var.s);
                return;
        }
    }
}
