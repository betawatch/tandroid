// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz8 b;

    public /* synthetic */ xz8(yz8 yz8Var, byte b) {
        this.a = b;
        this.b = yz8Var;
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
        s19[] s19VarArr;
        byte b2 = this.a;
        yz8 yz8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (yz8Var.b) {
                    s19[] s19VarArr2 = yz8Var.c;
                    s19 s19Var = s19VarArr2[0];
                    s19[] s19VarArr3 = yz8Var.d;
                    b = 2;
                    s19VarArr = new s19[]{s19Var, s19VarArr3[0], s19VarArr2[1], s19VarArr3[1], s19VarArr2[2], s19VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    s19 s19Var2 = s19VarArr[i];
                    s19 s19Var3 = s19VarArr[i + 1];
                    if (s19Var2 != null && !s19Var2.c && s19Var2.f) {
                        s19Var2.e = true;
                        if (s19Var3 != null) {
                            Bitmap bitmap = s19Var3.b;
                            if (!s19Var3.d) {
                                if (bitmap.getWidth() == s19Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (s19Var3 != null) {
                            s19Var3.a();
                        }
                        s19Var3 = new s19();
                        Bitmap createBitmap = Bitmap.createBitmap(s19Var2.b.getWidth(), s19Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        s19Var3.b = createBitmap;
                        s19Var3.a = new Canvas(createBitmap);
                        synchronized (yz8Var.b) {
                            s19[] s19VarArr4 = yz8Var.d;
                            int i2 = 0;
                            while (true) {
                                s19[] s19VarArr5 = yz8Var.c;
                                if (i2 >= s19VarArr5.length) {
                                    i2 = 0;
                                } else if (s19VarArr5[i2] != s19Var2) {
                                    i2++;
                                }
                            }
                            s19VarArr4[i2] = s19Var3;
                        }
                        Bitmap bitmap2 = s19Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / yt7.J2));
                        synchronized (yz8Var.b) {
                            if (!s19Var3.d) {
                                s19Var3.f = false;
                                s19Var3.b.eraseColor(0);
                            }
                            s19Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            s19Var3.f = true;
                            Bitmap bitmap3 = s19Var3.b;
                            int i3 = 0;
                            while (true) {
                                s19[] s19VarArr6 = yz8Var.c;
                                if (i3 >= s19VarArr6.length) {
                                    i3 = 0;
                                } else if (s19VarArr6[i3] != s19Var2) {
                                    i3++;
                                }
                            }
                            yz8Var.a(i3, bitmap3);
                        }
                        if (!s19Var2.d) {
                            s19Var2.f = false;
                            s19Var2.b.eraseColor(0);
                        }
                        s19Var2.e = false;
                        if (!s19Var2.d && s19Var2.c) {
                            s19Var2.d = true;
                            s19Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && yz8Var.e && yz8Var.h != null) {
                    yz8Var.postInvalidateOnAnimation();
                }
                if (yz8Var.e && (yz8Var.G || yz8Var.I)) {
                    ul.e3(new xz8(yz8Var, b));
                    return;
                } else {
                    yz8Var.e = false;
                    return;
                }
            case 1:
                yz8Var.I = true;
                yz8Var.postInvalidateOnAnimation();
                return;
            default:
                yz8Var.b();
                t19.a.postRunnable(yz8Var.s);
                return;
        }
    }
}
