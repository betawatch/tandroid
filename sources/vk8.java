// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ vk8(w41 w41Var, byte b) {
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
        no2 no2Var;
        byte b = this.a;
        w41 w41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) w41Var.c;
                vl8 vl8Var = photoViewer.F2;
                if (vl8Var != null) {
                    xpc xpcVar = photoViewer.G2;
                    if (vl8Var.e != xpcVar) {
                        vl8Var.c = false;
                        vl8Var.d = false;
                        if (vl8Var.b) {
                            vl8Var.a++;
                            vl8Var.b = false;
                        }
                        vl8Var.setImageResource(R.color.transparent);
                    }
                    if (xpcVar != null) {
                        r94 r94Var = xpcVar.d;
                        if (r94Var != null) {
                            try {
                                r94Var.y1();
                                is4 is4Var = r94Var.S;
                                if (is4Var != null && (no2Var = is4Var.L) != null) {
                                    int i = no2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = xpcVar.U() - xpcVar.S();
                        if (!vl8Var.c && !vl8Var.d && !vl8Var.b && U < 5250.0f) {
                            Uri uri = xpcVar.G;
                            int i2 = vl8Var.a + 1;
                            vl8Var.a = i2;
                            Utilities.e.b(new yc5((Object) vl8Var, (Object) uri, i2, (byte) 27));
                            vl8Var.b = true;
                        }
                    }
                    vl8Var.e = xpcVar;
                    break;
                }
                break;
            case 1:
                vl8 vl8Var2 = ((PhotoViewer) w41Var.c).F2;
                int i3 = vl8.r;
                vl8Var2.a();
                break;
            default:
                vl8 vl8Var3 = ((PhotoViewer) w41Var.c).F2;
                int i4 = vl8.r;
                vl8Var3.a();
                break;
        }
    }
}
