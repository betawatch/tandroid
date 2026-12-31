// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx8 b;

    public /* synthetic */ vx8(wx8 wx8Var, byte b) {
        this.a = b;
        this.b = wx8Var;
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
        tz8[] tz8VarArr;
        byte b2 = this.a;
        wx8 wx8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (wx8Var.b) {
                    tz8[] tz8VarArr2 = wx8Var.c;
                    tz8 tz8Var = tz8VarArr2[0];
                    tz8[] tz8VarArr3 = wx8Var.d;
                    b = 2;
                    tz8VarArr = new tz8[]{tz8Var, tz8VarArr3[0], tz8VarArr2[1], tz8VarArr3[1], tz8VarArr2[2], tz8VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    tz8 tz8Var2 = tz8VarArr[i];
                    tz8 tz8Var3 = tz8VarArr[i + 1];
                    if (tz8Var2 != null && !tz8Var2.c && tz8Var2.f) {
                        tz8Var2.e = true;
                        if (tz8Var3 != null) {
                            Bitmap bitmap = tz8Var3.b;
                            if (!tz8Var3.d) {
                                if (bitmap.getWidth() == tz8Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (tz8Var3 != null) {
                            tz8Var3.a();
                        }
                        tz8Var3 = new tz8();
                        Bitmap createBitmap = Bitmap.createBitmap(tz8Var2.b.getWidth(), tz8Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        tz8Var3.b = createBitmap;
                        tz8Var3.a = new Canvas(createBitmap);
                        synchronized (wx8Var.b) {
                            tz8[] tz8VarArr4 = wx8Var.d;
                            int i2 = 0;
                            while (true) {
                                tz8[] tz8VarArr5 = wx8Var.c;
                                if (i2 >= tz8VarArr5.length) {
                                    i2 = 0;
                                } else if (tz8VarArr5[i2] != tz8Var2) {
                                    i2++;
                                }
                            }
                            tz8VarArr4[i2] = tz8Var3;
                        }
                        Bitmap bitmap2 = tz8Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / ws7.J2));
                        synchronized (wx8Var.b) {
                            if (!tz8Var3.d) {
                                tz8Var3.f = false;
                                tz8Var3.b.eraseColor(0);
                            }
                            tz8Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            tz8Var3.f = true;
                            Bitmap bitmap3 = tz8Var3.b;
                            int i3 = 0;
                            while (true) {
                                tz8[] tz8VarArr6 = wx8Var.c;
                                if (i3 >= tz8VarArr6.length) {
                                    i3 = 0;
                                } else if (tz8VarArr6[i3] != tz8Var2) {
                                    i3++;
                                }
                            }
                            wx8Var.a(i3, bitmap3);
                        }
                        if (!tz8Var2.d) {
                            tz8Var2.f = false;
                            tz8Var2.b.eraseColor(0);
                        }
                        tz8Var2.e = false;
                        if (!tz8Var2.d && tz8Var2.c) {
                            tz8Var2.d = true;
                            tz8Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && wx8Var.e && wx8Var.h != null) {
                    wx8Var.postInvalidateOnAnimation();
                }
                if (wx8Var.e && (wx8Var.J || wx8Var.L)) {
                    pm.h3(new vx8(wx8Var, b));
                    return;
                } else {
                    wx8Var.e = false;
                    return;
                }
            case 1:
                wx8Var.L = true;
                wx8Var.postInvalidateOnAnimation();
                return;
            default:
                wx8Var.b();
                uz8.a.postRunnable(wx8Var.s);
                return;
        }
    }
}
