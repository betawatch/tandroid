// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yz5 implements m42 {
    public final /* synthetic */ c06 a;

    public yz5(c06 c06Var) {
        this.a = c06Var;
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s42 s42Var;
        c06 c06Var = this.a;
        e eVar = c06Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (s42Var = c06Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            s42Var.X(i);
            if (i == 0) {
                c06Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = s42Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = c06Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            woa woaVar = new woa();
            arrayList.add(woaVar);
            if (obj instanceof f17) {
                f17 f17Var = (f17) obj;
                String str = f17Var.h;
                if (str != null) {
                    woaVar.c = str;
                } else {
                    woaVar.c = f17Var.I;
                }
                woaVar.e = f17Var.c;
                woaVar.f = f17Var.g;
                woaVar.k = f17Var.s;
                woaVar.p = f17Var.d();
                woaVar.o = f17Var.b;
                woaVar.z = f17Var.m;
                woaVar.q = true;
                CharSequence charSequence = f17Var.a;
                woaVar.d = charSequence != null ? charSequence.toString() : null;
                woaVar.i = f17Var.n;
                woaVar.j = f17Var.r;
                woaVar.h = f17Var.x;
                TLRPC.VideoSize videoSize = f17Var.S;
                woaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof j17) {
                j17 j17Var = (j17) obj;
                String str2 = j17Var.h;
                if (str2 != null) {
                    woaVar.c = str2;
                } else {
                    woaVar.l = j17Var;
                }
                woaVar.e = j17Var.c;
                woaVar.f = j17Var.g;
                woaVar.k = j17Var.s;
                CharSequence charSequence2 = j17Var.I;
                woaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                woaVar.i = j17Var.n;
                woaVar.j = j17Var.r;
                woaVar.h = j17Var.x;
                TLRPC.BotInlineResult botInlineResult = j17Var.N;
                if (botInlineResult != null && j17Var.H) {
                    woaVar.m = botInlineResult;
                    woaVar.n = j17Var.O;
                }
                System.currentTimeMillis();
            }
        }
        c06Var.e(arrayList, z5);
        if (i != 8) {
            c06Var.c.V(true);
        }
    }

    @Override // m42
    public final boolean J0() {
        return false;
    }

    @Override // m42
    public final void N() {
        this.a.q();
    }

    @Override // m42
    public final void l0() {
        an.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override // m42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
