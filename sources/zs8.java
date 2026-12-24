// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n61 b;

    public /* synthetic */ zs8(n61 n61Var, byte b) {
        this.a = b;
        this.b = n61Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tq2 tq2Var;
        byte b = this.a;
        n61 n61Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) n61Var.c;
                xt8 xt8Var = photoViewer.I2;
                if (xt8Var != null) {
                    m2d m2dVar = photoViewer.J2;
                    if (xt8Var.e != m2dVar) {
                        xt8Var.c = false;
                        xt8Var.d = false;
                        if (xt8Var.b) {
                            xt8Var.a++;
                            xt8Var.b = false;
                        }
                        xt8Var.setImageResource(R.color.transparent);
                    }
                    if (m2dVar != null) {
                        ae4 ae4Var = m2dVar.d;
                        if (ae4Var != null) {
                            try {
                                ae4Var.B1();
                                ix4 ix4Var = ae4Var.S;
                                if (ix4Var != null && (tq2Var = ix4Var.L) != null) {
                                    int i = tq2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = m2dVar.U() - m2dVar.S();
                        if (!xt8Var.c && !xt8Var.d && !xt8Var.b && U < 5250.0f) {
                            Uri uri = m2dVar.J;
                            int i2 = xt8Var.a + 1;
                            xt8Var.a = i2;
                            Utilities.e.b(new xf5((Object) xt8Var, (Object) uri, i2, (byte) 26));
                            xt8Var.b = true;
                        }
                    }
                    xt8Var.e = m2dVar;
                    break;
                }
                break;
            case 1:
                xt8 xt8Var2 = ((PhotoViewer) n61Var.c).I2;
                int i3 = xt8.r;
                xt8Var2.a();
                break;
            default:
                xt8 xt8Var3 = ((PhotoViewer) n61Var.c).I2;
                int i4 = xt8.r;
                xt8Var3.a();
                break;
        }
    }
}
