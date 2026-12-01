// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vq5 implements d22 {
    public final /* synthetic */ zq5 a;

    public vq5(zq5 zq5Var) {
        this.a = zq5Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void L() {
        this.a.q();
    }

    @Override // d22
    public final void b0() {
        gl.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override // d22
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var;
        zq5 zq5Var = this.a;
        e eVar = zq5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (j22Var = zq5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            j22Var.Y(i);
            if (i == 0) {
                zq5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = j22Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = zq5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            mca mcaVar = new mca();
            arrayList.add(mcaVar);
            if (obj instanceof sr6) {
                sr6 sr6Var = (sr6) obj;
                String str = sr6Var.h;
                if (str != null) {
                    mcaVar.c = str;
                } else {
                    mcaVar.c = sr6Var.I;
                }
                mcaVar.e = sr6Var.c;
                mcaVar.f = sr6Var.g;
                mcaVar.k = sr6Var.s;
                mcaVar.p = sr6Var.d();
                mcaVar.o = sr6Var.b;
                mcaVar.z = sr6Var.m;
                mcaVar.q = true;
                CharSequence charSequence = sr6Var.a;
                mcaVar.d = charSequence != null ? charSequence.toString() : null;
                mcaVar.i = sr6Var.n;
                mcaVar.j = sr6Var.r;
                mcaVar.h = sr6Var.x;
                TLRPC.VideoSize videoSize = sr6Var.S;
                mcaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof wr6) {
                wr6 wr6Var = (wr6) obj;
                String str2 = wr6Var.h;
                if (str2 != null) {
                    mcaVar.c = str2;
                } else {
                    mcaVar.l = wr6Var;
                }
                mcaVar.e = wr6Var.c;
                mcaVar.f = wr6Var.g;
                mcaVar.k = wr6Var.s;
                CharSequence charSequence2 = wr6Var.I;
                mcaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                mcaVar.i = wr6Var.n;
                mcaVar.j = wr6Var.r;
                mcaVar.h = wr6Var.x;
                TLRPC.BotInlineResult botInlineResult = wr6Var.N;
                if (botInlineResult != null && wr6Var.H) {
                    mcaVar.m = botInlineResult;
                    mcaVar.n = wr6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        zq5Var.e(arrayList, z5);
        if (i != 8) {
            zq5Var.c.W(true);
        }
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
