// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            af0 af0Var = x3cVar.b;
            kr4.q(af0Var, tL_forumTopic, false, false, null);
            if (af0Var != null && af0Var.getImageReceiver() != null && (af0Var.getImageReceiver().t() instanceof jr4)) {
                ((jr4) af0Var.getImageReceiver().t()).a(xtb.w0(null, xtb.c9, false));
            }
            x3cVar.c.setText(tL_forumTopic.title);
            TextView textView = x3cVar.d;
            zg7 s1 = zg7.s1(ygc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + fu7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? pf6.a0("NotificationsMutedForHint", null, 2131747614, pf6.c0(i2)) : pf6.M0(2131747615, null);
            } else {
                M0 = pf6.M0(2131747570, null);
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
            qqbVar.o(R.drawable.msg_contact_add, pf6.M0(2131747637, null), true);
            qqbVar.g(xtb.v6, xtb.u6);
            vub.h(xtb.d6, null, qqbVar);
            view = qqbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            x3c x3cVar = new x3c(context);
            af0 af0Var = new af0(context);
            x3cVar.b = af0Var;
            x3cVar.addView(af0Var, tye.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            x3cVar.c = textView;
            jg4.w(textView, xtb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            x3cVar.addView(textView, tye.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            x3cVar.d = textView2;
            vub.X(textView2, xtb.y6, null);
            textView2.setTextSize(1, 14.0f);
            x3cVar.addView(textView2, tye.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            vub.h(xtb.d6, null, x3cVar);
            view = x3cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    qqb qqbVar2 = new qqb(viewGroup.getContext());
                    qqbVar2.k(pf6.M0(2131747629, null), false);
                    qqbVar2.g(-1, xtb.p7);
                    vub.h(xtb.d6, null, qqbVar2);
                    view = qqbVar2;
                }
                return ny6.h(view2, view2, -1, -2);
            }
            view = new fia(viewGroup.getContext(), (dn9) null);
        }
        view2 = view;
        return ny6.h(view2, view2, -1, -2);
    }
}
