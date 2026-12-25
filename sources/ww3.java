// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww3 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax3 b;

    public /* synthetic */ ww3(ax3 ax3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                zw3 zw3Var = ax3Var.n;
                if (zw3Var != null) {
                    zw3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (ax3Var.c && ax3Var.r != null) {
                    ax3Var.n.b(R.raw.ic_save_to_gallery, 3500, uo6.N0("VideoSavedHint"));
                    ax3Var.c = false;
                    ax3Var.d();
                    ax3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                ax3Var.c = false;
                ax3Var.d();
                zw3 zw3Var2 = ax3Var.n;
                if (zw3Var2 != null) {
                    zw3Var2.a();
                    ax3Var.n = null;
                }
                zw3 zw3Var3 = new zw3(ax3Var.getContext());
                ax3Var.n = zw3Var3;
                zw3Var3.b(R.raw.ic_save_to_gallery, 2500, uo6.N0("PhotoSavedHint"));
                ax3Var.b.addView(ax3Var.n);
                ax3Var.w = uri2;
                break;
        }
    }
}
