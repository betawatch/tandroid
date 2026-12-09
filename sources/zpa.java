// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zpa extends gf9 {
    public final Context c;
    public final /* synthetic */ kra d;

    public zpa(kra kraVar, Context context) {
        this.d = kraVar;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        zqa[] zqaVarArr = this.d.w1;
        return zqaVarArr[5].a.size() != 0 || zqaVarArr[5].g;
    }

    @Override // mf9
    public final int b() {
        zqa[] zqaVarArr = this.d.w1;
        if (zqaVarArr[5].a.size() != 0 || zqaVarArr[5].g) {
            return zqaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // mf9
    public final long c(int i) {
        return i;
    }

    @Override // mf9
    public final int d(int i) {
        zqa[] zqaVarArr = this.d.w1;
        return (zqaVarArr[5].a.size() != 0 || zqaVarArr[5].g) ? 12 : 11;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        if (ig9Var.f == 12) {
            kra kraVar = this.d;
            pa7 pa7Var = (pa7) kraVar.w1[5].a.get(i);
            TLRPC.Document F0 = pa7Var.F0();
            if (F0 != null) {
                View view = ig9Var.a;
                if (view instanceof cz2) {
                    cz2 cz2Var = (cz2) view;
                    cz2Var.d(pa7Var.k.date, pa7Var, F0);
                    if (kraVar.F1) {
                        cz2Var.c(kraVar.c1[(pa7.B0(pa7Var.k) > kraVar.m1 ? 1 : (pa7.B0(pa7Var.k) == kraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(pa7Var.f1()) >= 0, !kraVar.e1);
                    } else {
                        cz2Var.c(false, !kraVar.e1);
                    }
                }
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.d;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = kra.H(5, kraVar.m1, iwbVar, context);
            H.setLayoutParams(new uf9(-1, -1));
            return new re9(H);
        }
        cz2 cz2Var = new cz2(iwbVar, context, true);
        cz2Var.setCanPreviewGif(true);
        return new re9(cz2Var);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof cz2) {
            ImageReceiver photoImage = ((cz2) view).getPhotoImage();
            if (this.d.n0[0].F == 5) {
                photoImage.u0 = true;
                photoImage.w0(false);
            } else {
                photoImage.u0 = false;
                photoImage.x0();
            }
        }
    }
}
