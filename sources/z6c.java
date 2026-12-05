// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z6c extends sd9 {
    public final /* synthetic */ b7c c;

    public z6c(b7c b7cVar) {
        this.c = b7cVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 3 || i == 2;
    }

    @Override // yd9
    public final int b() {
        b7c b7cVar = this.c;
        if (b7cVar.o0) {
            return 0;
        }
        return b7cVar.n0;
    }

    @Override // yd9
    public final int d(int i) {
        b7c b7cVar = this.c;
        if (i == b7cVar.k0 || i == b7cVar.h0) {
            return 1;
        }
        if (i < b7cVar.i0 || i >= b7cVar.j0) {
            return (i < b7cVar.l0 || i >= b7cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        View view = ue9Var.a;
        b7c b7cVar = this.c;
        f7c f7cVar = b7cVar.w0;
        if (d(i) == 1) {
            q95 q95Var = (q95) view;
            if (i == b7cVar.h0) {
                q95Var.setText(ag6.M0(2131743592, null));
            }
            if (i == b7cVar.k0) {
                q95Var.setText(ag6.M0(2131745428, null));
            }
        }
        if (d(i) == 2) {
            n5c n5cVar = (n5c) view;
            n5cVar.setTopic((TLRPC.TL_forumTopic) b7cVar.f0.get(i - b7cVar.i0));
            n5cVar.d = i != b7cVar.j0 - 1;
        }
        if (d(i) == 3) {
            e97 e97Var = (e97) b7cVar.g0.get(i - b7cVar.l0);
            c7c c7cVar = (c7c) view;
            c7cVar.b5 = i != b7cVar.m0 - 1;
            i2 = ((e) f7cVar).currentAccount;
            long c2 = e97.c2(i2, e97Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = f7cVar.s.f(f7cVar.a, c2);
            if (f != null) {
                c7cVar.g0(f, e97.B0(e97Var.k), e97Var, false, false);
                c7cVar.setTopicIcon(f);
            } else {
                ef4.b("cant find topic " + c2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [c7c, mh3] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        f7c f7cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new q95(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new n5c(viewGroup.getContext());
        } else {
            if (i != 3) {
                ol4.i("unsupported view type");
                return null;
            }
            ?? c7cVar = new c7c(f7cVar, viewGroup.getContext(), true);
            z = ((e) f7cVar).inPreviewMode;
            c7cVar.l0 = z;
            frameLayout = c7cVar;
        }
        frameLayout.setLayoutParams(new ge9(-1, -2));
        return new dd9(frameLayout);
    }
}
