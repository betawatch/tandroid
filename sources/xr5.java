// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xr5 implements q22 {
    public final /* synthetic */ bs5 a;

    public xr5(bs5 bs5Var) {
        this.a = bs5Var;
    }

    @Override // q22
    public final void L() {
        this.a.q();
    }

    @Override // q22
    public final void b0() {
        pl.v1(this.a.a.getFragmentView().findFocus());
    }

    @Override // q22
    public final void o(p1 p1Var) {
        p1Var.run();
    }

    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        bs5 bs5Var = this.a;
        e eVar = bs5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (w22Var = bs5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            w22Var.Y(i);
            if (i == 0) {
                bs5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = bs5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            jea jeaVar = new jea();
            arrayList.add(jeaVar);
            if (obj instanceof ws6) {
                ws6 ws6Var = (ws6) obj;
                String str = ws6Var.h;
                if (str != null) {
                    jeaVar.c = str;
                } else {
                    jeaVar.c = ws6Var.I;
                }
                jeaVar.e = ws6Var.c;
                jeaVar.f = ws6Var.g;
                jeaVar.k = ws6Var.s;
                jeaVar.p = ws6Var.d();
                jeaVar.o = ws6Var.b;
                jeaVar.z = ws6Var.m;
                jeaVar.q = true;
                CharSequence charSequence = ws6Var.a;
                jeaVar.d = charSequence != null ? charSequence.toString() : null;
                jeaVar.i = ws6Var.n;
                jeaVar.j = ws6Var.r;
                jeaVar.h = ws6Var.x;
                TLRPC.VideoSize videoSize = ws6Var.S;
                jeaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof at6) {
                at6 at6Var = (at6) obj;
                String str2 = at6Var.h;
                if (str2 != null) {
                    jeaVar.c = str2;
                } else {
                    jeaVar.l = at6Var;
                }
                jeaVar.e = at6Var.c;
                jeaVar.f = at6Var.g;
                jeaVar.k = at6Var.s;
                CharSequence charSequence2 = at6Var.I;
                jeaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                jeaVar.i = at6Var.n;
                jeaVar.j = at6Var.r;
                jeaVar.h = at6Var.x;
                TLRPC.BotInlineResult botInlineResult = at6Var.N;
                if (botInlineResult != null && at6Var.H) {
                    jeaVar.m = botInlineResult;
                    jeaVar.n = at6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        bs5Var.e(arrayList, z5);
        if (i != 8) {
            bs5Var.c.W(true);
        }
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
