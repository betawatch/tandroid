// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class v5c extends la {
    public final /* synthetic */ x5c d;

    public v5c(x5c x5cVar) {
        this.d = x5cVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // sc9
    public final int b() {
        return this.d.d.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((w5c) this.d.d.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String M0;
        x5c x5cVar = this.d;
        ArrayList arrayList = x5cVar.d;
        if (((w5c) arrayList.get(i)).a == 2) {
            x3c x3cVar = (x3c) pd9Var.a;
            long j = x5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((w5c) arrayList.get(i)).c;
            bf0 bf0Var = x3cVar.b;
            lr4.q(bf0Var, tL_forumTopic, false, false, null);
            if (bf0Var != null && bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof kr4)) {
                ((kr4) bf0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
            }
            x3cVar.c.setText(tL_forumTopic.title);
            TextView textView = x3cVar.d;
            ah7 s1 = ah7.s1(ygc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + fu7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? qf6.a0("NotificationsMutedForHint", null, 2131747614, qf6.c0(i2)) : qf6.M0(2131747615, null);
            } else {
                M0 = qf6.M0(2131747570, null);
            }
            textView.setText(M0);
            x3cVar.a = i == arrayList.size() - 1 || ((w5c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            qqb qqbVar = new qqb(viewGroup.getContext());
            qqbVar.o(R.drawable.msg_contact_add, qf6.M0(2131747637, null), true);
            qqbVar.g(wtb.v6, wtb.u6);
            uub.h(wtb.d6, null, qqbVar);
            view = qqbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            x3c x3cVar = new x3c(context);
            bf0 bf0Var = new bf0(context);
            x3cVar.b = bf0Var;
            x3cVar.addView(bf0Var, sye.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            x3cVar.c = textView;
            zt2.t(textView, wtb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            x3cVar.addView(textView, sye.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            x3cVar.d = textView2;
            uub.X(textView2, wtb.y6, null);
            textView2.setTextSize(1, 14.0f);
            x3cVar.addView(textView2, sye.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            uub.h(wtb.d6, null, x3cVar);
            view = x3cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    qqb qqbVar2 = new qqb(viewGroup.getContext());
                    qqbVar2.k(qf6.M0(2131747629, null), false);
                    qqbVar2.g(-1, wtb.p7);
                    uub.h(wtb.d6, null, qqbVar2);
                    view = qqbVar2;
                }
                return x07.h(view2, view2, -1, -2);
            }
            view = new fia(viewGroup.getContext(), (ep9) null);
        }
        view2 = view;
        return x07.h(view2, view2, -1, -2);
    }
}
