// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yp5 implements q12 {
    public final /* synthetic */ cq5 a;

    public yp5(cq5 cq5Var) {
        this.a = cq5Var;
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        cq5 cq5Var = this.a;
        e eVar = cq5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (s12Var = cq5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            s12Var.I(i);
            if (i == 0) {
                cq5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = cq5Var.c.d2.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            jba jbaVar = new jba();
            arrayList.add(jbaVar);
            if (obj instanceof uq6) {
                uq6 uq6Var = (uq6) obj;
                String str = uq6Var.h;
                if (str != null) {
                    jbaVar.c = str;
                } else {
                    jbaVar.c = uq6Var.I;
                }
                jbaVar.e = uq6Var.c;
                jbaVar.f = uq6Var.g;
                jbaVar.k = uq6Var.s;
                jbaVar.p = uq6Var.d();
                jbaVar.o = uq6Var.b;
                jbaVar.z = uq6Var.m;
                jbaVar.q = true;
                CharSequence charSequence = uq6Var.a;
                jbaVar.d = charSequence != null ? charSequence.toString() : null;
                jbaVar.i = uq6Var.n;
                jbaVar.j = uq6Var.r;
                jbaVar.h = uq6Var.x;
                TLRPC.VideoSize videoSize = uq6Var.S;
                jbaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof yq6) {
                yq6 yq6Var = (yq6) obj;
                String str2 = yq6Var.h;
                if (str2 != null) {
                    jbaVar.c = str2;
                } else {
                    jbaVar.l = yq6Var;
                }
                jbaVar.e = yq6Var.c;
                jbaVar.f = yq6Var.g;
                jbaVar.k = yq6Var.s;
                CharSequence charSequence2 = yq6Var.I;
                jbaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                jbaVar.i = yq6Var.n;
                jbaVar.j = yq6Var.r;
                jbaVar.h = yq6Var.x;
                TLRPC.BotInlineResult botInlineResult = yq6Var.N;
                if (botInlineResult != null && yq6Var.H) {
                    jbaVar.m = botInlineResult;
                    jbaVar.n = yq6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        cq5Var.e(arrayList, z5);
        if (i != 8) {
            cq5Var.c.a(true);
        }
    }

    @Override // q12
    public final boolean J() {
        return false;
    }

    @Override // q12
    public final boolean O0() {
        return false;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override // q12
    public final void f0() {
        this.a.q();
    }

    @Override // q12
    public final void m0() {
        hl.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
    }

    @Override // q12
    public final void v0(Object obj) {
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
