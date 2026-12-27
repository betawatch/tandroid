// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h61 b;

    public /* synthetic */ vs8(h61 h61Var, byte b) {
        this.a = b;
        this.b = h61Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lq2 lq2Var;
        byte b = this.a;
        h61 h61Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) h61Var.c;
                tt8 tt8Var = photoViewer.I2;
                if (tt8Var != null) {
                    rle rleVar = photoViewer.J2;
                    if (tt8Var.e != rleVar) {
                        tt8Var.c = false;
                        tt8Var.d = false;
                        if (tt8Var.b) {
                            tt8Var.a++;
                            tt8Var.b = false;
                        }
                        tt8Var.setImageResource(R.color.transparent);
                    }
                    if (rleVar != null) {
                        td4 td4Var = rleVar.d;
                        if (td4Var != null) {
                            try {
                                td4Var.B1();
                                cx4 cx4Var = td4Var.S;
                                if (cx4Var != null && (lq2Var = cx4Var.L) != null) {
                                    int i = lq2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = rleVar.U() - rleVar.S();
                        if (!tt8Var.c && !tt8Var.d && !tt8Var.b && U < 5250.0f) {
                            Uri uri = rleVar.J;
                            int i2 = tt8Var.a + 1;
                            tt8Var.a = i2;
                            Utilities.e.b(new pf5((Object) tt8Var, (Object) uri, i2, (byte) 26));
                            tt8Var.b = true;
                        }
                    }
                    tt8Var.e = rleVar;
                    break;
                }
                break;
            case 1:
                tt8 tt8Var2 = ((PhotoViewer) h61Var.c).I2;
                int i3 = tt8.r;
                tt8Var2.a();
                break;
            default:
                tt8 tt8Var3 = ((PhotoViewer) h61Var.c).I2;
                int i4 = tt8.r;
                tt8Var3.a();
                break;
        }
    }
}
