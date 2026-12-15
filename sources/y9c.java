// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y9c extends fg9 {
    public final /* synthetic */ z9c c;

    public y9c(z9c z9cVar) {
        this.c = z9cVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // lg9
    public final int b() {
        z9c z9cVar = this.c;
        if (z9cVar.o0) {
            return 0;
        }
        return z9cVar.n0;
    }

    @Override // lg9
    public final int d(int i) {
        z9c z9cVar = this.c;
        if (i == z9cVar.k0 || i == z9cVar.h0) {
            return 1;
        }
        if (i < z9cVar.i0 || i >= z9cVar.j0) {
            return (i < z9cVar.l0 || i >= z9cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        View view = hh9Var.a;
        z9c z9cVar = this.c;
        dac dacVar = z9cVar.w0;
        if (d(i) == 1) {
            yb5 yb5Var = (yb5) view;
            if (i == z9cVar.h0) {
                yb5Var.setText(ki6.M0(2131743554, null));
            }
            if (i == z9cVar.k0) {
                yb5Var.setText(ki6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            m8c m8cVar = (m8c) view;
            m8cVar.setTopic((TLRPC.TL_forumTopic) z9cVar.f0.get(i - z9cVar.i0));
            m8cVar.d = i != z9cVar.j0 - 1;
        }
        if (d(i) == 3) {
            db7 db7Var = (db7) z9cVar.g0.get(i - z9cVar.l0);
            aac aacVar = (aac) view;
            aacVar.a5 = i != z9cVar.m0 - 1;
            i2 = ((e) dacVar).currentAccount;
            long c2 = db7.c2(i2, db7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = dacVar.s.f(dacVar.a, c2);
            if (f != null) {
                aacVar.f0(f, db7.B0(db7Var.k), db7Var, false, false);
                aacVar.setTopicIcon(f);
            } else {
                cg4.b("cant find topic " + c2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [aac, ki3] */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        dac dacVar = this.c.w0;
        if (i == 1) {
            frameLayout = new yb5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new m8c(viewGroup.getContext());
        } else {
            if (i != 3) {
                lm4.j("unsupported view type");
                return null;
            }
            ?? aacVar = new aac(dacVar, viewGroup.getContext(), true);
            z = ((e) dacVar).inPreviewMode;
            aacVar.k0 = z;
            frameLayout = aacVar;
        }
        frameLayout.setLayoutParams(new tg9(-1, -2));
        return new qf9(frameLayout);
    }
}
