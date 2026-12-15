// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w9c extends dg9 {
    public final /* synthetic */ x9c c;

    public w9c(x9c x9cVar) {
        this.c = x9cVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // jg9
    public final int b() {
        x9c x9cVar = this.c;
        if (x9cVar.o0) {
            return 0;
        }
        return x9cVar.n0;
    }

    @Override // jg9
    public final int d(int i) {
        x9c x9cVar = this.c;
        if (i == x9cVar.k0 || i == x9cVar.h0) {
            return 1;
        }
        if (i < x9cVar.i0 || i >= x9cVar.j0) {
            return (i < x9cVar.l0 || i >= x9cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        View view = fh9Var.a;
        x9c x9cVar = this.c;
        bac bacVar = x9cVar.w0;
        if (d(i) == 1) {
            vb5 vb5Var = (vb5) view;
            if (i == x9cVar.h0) {
                vb5Var.setText(ii6.M0(2131743554, null));
            }
            if (i == x9cVar.k0) {
                vb5Var.setText(ii6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            k8c k8cVar = (k8c) view;
            k8cVar.setTopic((TLRPC.TL_forumTopic) x9cVar.f0.get(i - x9cVar.i0));
            k8cVar.d = i != x9cVar.j0 - 1;
        }
        if (d(i) == 3) {
            bb7 bb7Var = (bb7) x9cVar.g0.get(i - x9cVar.l0);
            y9c y9cVar = (y9c) view;
            y9cVar.a5 = i != x9cVar.m0 - 1;
            i2 = ((e) bacVar).currentAccount;
            long c2 = bb7.c2(i2, bb7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = bacVar.s.f(bacVar.a, c2);
            if (f != null) {
                y9cVar.f0(f, bb7.B0(bb7Var.k), bb7Var, false, false);
                y9cVar.setTopicIcon(f);
            } else {
                cg4.b("cant find topic " + c2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [ki3, y9c] */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        bac bacVar = this.c.w0;
        if (i == 1) {
            frameLayout = new vb5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new k8c(viewGroup.getContext());
        } else {
            if (i != 3) {
                lm4.j("unsupported view type");
                return null;
            }
            ?? y9cVar = new y9c(bacVar, viewGroup.getContext(), true);
            z = ((e) bacVar).inPreviewMode;
            y9cVar.k0 = z;
            frameLayout = y9cVar;
        }
        frameLayout.setLayoutParams(new rg9(-1, -2));
        return new of9(frameLayout);
    }
}
