// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y03 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ y03(boolean[] zArr, nr6 nr6Var, boolean[] zArr2, ngc ngcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = nr6Var;
        this.c = zArr2;
        this.f = ngcVar;
        this.h = iArr;
        this.d = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        int i = this.d;
        Object obj3 = this.e;
        boolean[] zArr = this.c;
        boolean[] zArr2 = this.b;
        switch (b) {
            case 0:
                ngc ngcVar = (ngc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((nr6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    ngcVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    break;
                }
                break;
            default:
                Context context = (Context) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                yt0 yt0Var = (yt0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    hga.e(context, i, user.id);
                    yt0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y03(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, yt0 yt0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = yt0Var;
    }
}
