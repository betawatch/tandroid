// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g61 b;

    public /* synthetic */ vr8(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kq2 kq2Var;
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) g61Var.c;
                ts8 ts8Var = photoViewer.I2;
                if (ts8Var != null) {
                    cke ckeVar = photoViewer.J2;
                    if (ts8Var.e != ckeVar) {
                        ts8Var.c = false;
                        ts8Var.d = false;
                        if (ts8Var.b) {
                            ts8Var.a++;
                            ts8Var.b = false;
                        }
                        ts8Var.setImageResource(R.color.transparent);
                    }
                    if (ckeVar != null) {
                        sd4 sd4Var = ckeVar.d;
                        if (sd4Var != null) {
                            try {
                                sd4Var.B1();
                                bx4 bx4Var = sd4Var.S;
                                if (bx4Var != null && (kq2Var = bx4Var.L) != null) {
                                    int i = kq2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = ckeVar.U() - ckeVar.S();
                        if (!ts8Var.c && !ts8Var.d && !ts8Var.b && U < 5250.0f) {
                            Uri uri = ckeVar.J;
                            int i2 = ts8Var.a + 1;
                            ts8Var.a = i2;
                            Utilities.e.b(new nf5((Object) ts8Var, (Object) uri, i2, (byte) 26));
                            ts8Var.b = true;
                        }
                    }
                    ts8Var.e = ckeVar;
                    break;
                }
                break;
            case 1:
                ts8 ts8Var2 = ((PhotoViewer) g61Var.c).I2;
                int i3 = ts8.r;
                ts8Var2.a();
                break;
            default:
                ts8 ts8Var3 = ((PhotoViewer) g61Var.c).I2;
                int i4 = ts8.r;
                ts8Var3.a();
                break;
        }
    }
}
