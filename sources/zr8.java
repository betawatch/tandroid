// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;

    public /* synthetic */ zr8(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rq2 rq2Var;
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) l61Var.c;
                xs8 xs8Var = photoViewer.I2;
                if (xs8Var != null) {
                    a1d a1dVar = photoViewer.J2;
                    if (xs8Var.e != a1dVar) {
                        xs8Var.c = false;
                        xs8Var.d = false;
                        if (xs8Var.b) {
                            xs8Var.a++;
                            xs8Var.b = false;
                        }
                        xs8Var.setImageResource(R.color.transparent);
                    }
                    if (a1dVar != null) {
                        yd4 yd4Var = a1dVar.d;
                        if (yd4Var != null) {
                            try {
                                yd4Var.B1();
                                gx4 gx4Var = yd4Var.S;
                                if (gx4Var != null && (rq2Var = gx4Var.L) != null) {
                                    int i = rq2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = a1dVar.U() - a1dVar.S();
                        if (!xs8Var.c && !xs8Var.d && !xs8Var.b && U < 5250.0f) {
                            Uri uri = a1dVar.J;
                            int i2 = xs8Var.a + 1;
                            xs8Var.a = i2;
                            Utilities.e.b(new tf5((Object) xs8Var, (Object) uri, i2, (byte) 26));
                            xs8Var.b = true;
                        }
                    }
                    xs8Var.e = a1dVar;
                    break;
                }
                break;
            case 1:
                xs8 xs8Var2 = ((PhotoViewer) l61Var.c).I2;
                int i3 = xs8.r;
                xs8Var2.a();
                break;
            default:
                xs8 xs8Var3 = ((PhotoViewer) l61Var.c).I2;
                int i4 = xs8.r;
                xs8Var3.a();
                break;
        }
    }
}
