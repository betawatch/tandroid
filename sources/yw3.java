// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw3 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx3 b;

    public /* synthetic */ yw3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                bx3 bx3Var = cx3Var.n;
                if (bx3Var != null) {
                    bx3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (cx3Var.c && cx3Var.r != null) {
                    cx3Var.n.b(R.raw.ic_save_to_gallery, 3500, xo6.N0("VideoSavedHint"));
                    cx3Var.c = false;
                    cx3Var.d();
                    cx3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                cx3Var.c = false;
                cx3Var.d();
                bx3 bx3Var2 = cx3Var.n;
                if (bx3Var2 != null) {
                    bx3Var2.a();
                    cx3Var.n = null;
                }
                bx3 bx3Var3 = new bx3(cx3Var.getContext());
                cx3Var.n = bx3Var3;
                bx3Var3.b(R.raw.ic_save_to_gallery, 2500, xo6.N0("PhotoSavedHint"));
                cx3Var.b.addView(cx3Var.n);
                cx3Var.w = uri2;
                break;
        }
    }
}
