// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v4c extends lx5 {
    public boolean e;
    public final /* synthetic */ w4c f;

    public v4c(w4c w4cVar) {
        this.f = w4cVar;
    }

    @Override // lx5
    public final void a(RecyclerView recyclerView, yc9 yc9Var) {
        super.a(recyclerView, yc9Var);
        yc9Var.a.setPressed(false);
    }

    @Override // lx5
    public final int f(RecyclerView recyclerView, yc9 yc9Var) {
        w4c w4cVar = this.f;
        ArrayList arrayList = w4cVar.b;
        int m = lx5.m(0, 0);
        int b = yc9Var.b();
        if (b >= 0 && b < arrayList.size() && ((o4c) arrayList.get(b)).c != null && ae2.y(15, w4cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((o4c) arrayList.get(b)).c;
            if (w4cVar.b0.isEmpty()) {
                View view = yc9Var.a;
                if ((view instanceof t4c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((t4c) view).setSliding(true);
                    return lx5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return lx5.m(3, 0);
            }
        }
        return m;
    }

    @Override // lx5
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override // lx5
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        int b;
        w4c w4cVar = this.f;
        ArrayList arrayList = w4cVar.b;
        if (yc9Var.f != yc9Var2.f || (b = yc9Var2.b()) < 0 || b >= arrayList.size() || ((o4c) arrayList.get(b)).c == null || !((o4c) arrayList.get(b)).c.pinned) {
            return false;
        }
        n4c n4cVar = w4cVar.r;
        int b2 = yc9Var.b();
        int b3 = yc9Var2.b();
        w4c w4cVar2 = n4cVar.d;
        ArrayList arrayList2 = w4cVar2.b;
        arrayList2.add(b3, (o4c) arrayList2.remove(b2));
        gc9 itemAnimator = w4cVar2.O.getItemAnimator();
        k4c k4cVar = w4cVar2.J0;
        if (itemAnimator != k4cVar) {
            w4cVar2.O.setItemAnimator(k4cVar);
        }
        n4cVar.j(b2, b3);
        return true;
    }

    @Override // lx5
    public final void q(yc9 yc9Var, int i) {
        w4c w4cVar = this.f;
        if (i != 0) {
            w4cVar.O.M0(false);
            yc9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = w4cVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_forumTopic tL_forumTopic = ((o4c) arrayList.get(i2)).c;
            if (tL_forumTopic != null && tL_forumTopic.pinned) {
                arrayList2.add(Integer.valueOf(tL_forumTopic.id));
            }
        }
        w4cVar.getMessagesController().h4.w(arrayList2, w4cVar.a);
    }

    @Override // lx5
    public final void r(yc9 yc9Var) {
        if (yc9Var != null) {
            t4c t4cVar = (t4c) yc9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = t4cVar.O;
            w4c w4cVar = this.f;
            if (tL_forumTopic != null) {
                v3c v3cVar = w4cVar.getMessagesController().h4;
                long j = w4cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = t4cVar.O;
                v3cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            w4cVar.d1 = t4cVar;
            i4c i4cVar = w4cVar.O;
            boolean z = !t4cVar.O.hidden;
            int i = u4c.o3;
            i4cVar.H1(z, t4cVar);
            w4cVar.Y0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = t4cVar.d5;
            if (tL_forumTopic3 != null) {
                t4cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
