// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ yj8(w41 w41Var, byte b) {
        this.a = b;
        this.b = w41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bo2 bo2Var;
        byte b = this.a;
        w41 w41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) w41Var.c;
                yk8 yk8Var = photoViewer.F2;
                if (yk8Var != null) {
                    doc docVar = photoViewer.G2;
                    if (yk8Var.e != docVar) {
                        yk8Var.c = false;
                        yk8Var.d = false;
                        if (yk8Var.b) {
                            yk8Var.a++;
                            yk8Var.b = false;
                        }
                        yk8Var.setImageResource(R.color.transparent);
                    }
                    if (docVar != null) {
                        b94 b94Var = docVar.d;
                        if (b94Var != null) {
                            try {
                                b94Var.y1();
                                ur4 ur4Var = b94Var.S;
                                if (ur4Var != null && (bo2Var = ur4Var.L) != null) {
                                    int i = bo2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = docVar.U() - docVar.S();
                        if (!yk8Var.c && !yk8Var.d && !yk8Var.b && U < 5250.0f) {
                            Uri uri = docVar.G;
                            int i2 = yk8Var.a + 1;
                            yk8Var.a = i2;
                            Utilities.e.b(new yb5((Object) yk8Var, (Object) uri, i2, (byte) 26));
                            yk8Var.b = true;
                        }
                    }
                    yk8Var.e = docVar;
                    break;
                }
                break;
            case 1:
                yk8 yk8Var2 = ((PhotoViewer) w41Var.c).F2;
                int i3 = yk8.r;
                yk8Var2.a();
                break;
            default:
                yk8 yk8Var3 = ((PhotoViewer) w41Var.c).F2;
                int i4 = yk8.r;
                yk8Var3.a();
                break;
        }
    }
}
