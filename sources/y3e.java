// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y3e extends oa {
    public final /* synthetic */ a4e d;

    public y3e(a4e a4eVar) {
        this.d = a4eVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // to9
    public final int b() {
        return this.d.d.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((z3e) this.d.d.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        String M0;
        a4e a4eVar = this.d;
        ArrayList arrayList = a4eVar.d;
        if (((z3e) arrayList.get(i)).a == 2) {
            b2e b2eVar = (b2e) pp9Var.a;
            long j = a4eVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((z3e) arrayList.get(i)).c;
            vg0 vg0Var = b2eVar.b;
            jx4.p(vg0Var, tL_forumTopic, false, false, null);
            if (vg0Var != null && vg0Var.getImageReceiver() != null && (vg0Var.getImageReceiver().s() instanceof ix4)) {
                ((ix4) vg0Var.getImageReceiver().s()).a(ord.v0(null, ord.W8, false));
            }
            b2eVar.c.setText(tL_forumTopic.title);
            TextView textView = b2eVar.d;
            kq7 w1 = kq7.w1(mfe.w0);
            long j2 = tL_forumTopic.id;
            if (w1.getMessagesController().t2(j, j2, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + c58.p(j, j2, false), 0);
                M0 = i2 >= w1.getConnectionsManager().getCurrentTime() ? qo6.a0("NotificationsMutedForHint", null, 2131747465, qo6.c0(i2)) : qo6.M0(2131747466, null);
            } else {
                M0 = qo6.M0(2131747421, null);
            }
            textView.setText(M0);
            b2eVar.a = i == arrayList.size() - 1 || ((z3e) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            hod hodVar = new hod(viewGroup.getContext());
            hodVar.o(R.drawable.msg_contact_add, qo6.M0(2131747488, null), true);
            hodVar.g(ord.p6, ord.o6);
            qsd.h(ord.X5, null, hodVar);
            view = hodVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            b2e b2eVar = new b2e(context);
            vg0 vg0Var = new vg0(context);
            b2eVar.b = vg0Var;
            b2eVar.addView(vg0Var, tzg.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            b2eVar.c = textView;
            kl4.w(textView, ord.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            b2eVar.addView(textView, tzg.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            b2eVar.d = textView2;
            qsd.X(textView2, ord.s6, null);
            textView2.setTextSize(1, 14.0f);
            b2eVar.addView(textView2, tzg.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            qsd.h(ord.X5, null, b2eVar);
            view = b2eVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    hod hodVar2 = new hod(viewGroup.getContext());
                    hodVar2.k(qo6.M0(2131747480, null), false);
                    hodVar2.g(-1, ord.j7);
                    qsd.h(ord.X5, null, hodVar2);
                    view = hodVar2;
                }
                return qz6.h(view2, view2, -1, -2);
            }
            view = new iva(viewGroup.getContext(), (de9) null);
        }
        view2 = view;
        return qz6.h(view2, view2, -1, -2);
    }
}
