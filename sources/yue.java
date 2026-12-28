// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yue extends ma {
    public final /* synthetic */ ave d;

    public yue(ave aveVar) {
        this.d = aveVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // of9
    public final int b() {
        return this.d.d.size();
    }

    @Override // of9
    public final int d(int i) {
        return ((zue) this.d.d.get(i)).a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        String M0;
        ave aveVar = this.d;
        ArrayList arrayList = aveVar.d;
        if (((zue) arrayList.get(i)).a == 2) {
            ate ateVar = (ate) kg9Var.a;
            long j = aveVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((zue) arrayList.get(i)).c;
            cg0 cg0Var = ateVar.b;
            kt4.p(cg0Var, tL_forumTopic, false, false, null);
            if (cg0Var != null && cg0Var.getImageReceiver() != null && (cg0Var.getImageReceiver().s() instanceof jt4)) {
                ((jt4) cg0Var.getImageReceiver().s()).a(aje.v0(null, aje.W8, false));
            }
            ateVar.c.setText(tL_forumTopic.title);
            TextView textView = ateVar.d;
            gj7 w1 = gj7.w1(b6f.w0);
            long j2 = tL_forumTopic.id;
            if (w1.getMessagesController().t2(j, j2, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + xx7.p(j, j2, false), 0);
                M0 = i2 >= w1.getConnectionsManager().getCurrentTime() ? ki6.a0("NotificationsMutedForHint", null, 2131747465, ki6.c0(i2)) : ki6.M0(2131747466, null);
            } else {
                M0 = ki6.M0(2131747421, null);
            }
            textView.setText(M0);
            ateVar.a = i == arrayList.size() - 1 || ((zue) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            tfe tfeVar = new tfe(viewGroup.getContext());
            tfeVar.o(R.drawable.msg_contact_add, ki6.M0(2131747488, null), true);
            tfeVar.g(aje.p6, aje.o6);
            cke.h(aje.X5, null, tfeVar);
            view = tfeVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            ate ateVar = new ate(context);
            cg0 cg0Var = new cg0(context);
            ateVar.b = cg0Var;
            ateVar.addView(cg0Var, nqh.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            ateVar.c = textView;
            rh4.w(textView, aje.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            ateVar.addView(textView, nqh.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            ateVar.d = textView2;
            cke.X(textView2, aje.s6, null);
            textView2.setTextSize(1, 14.0f);
            ateVar.addView(textView2, nqh.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            cke.h(aje.X5, null, ateVar);
            view = ateVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    tfe tfeVar2 = new tfe(viewGroup.getContext());
                    tfeVar2.k(ki6.M0(2131747480, null), false);
                    tfeVar2.g(-1, aje.j7);
                    cke.h(aje.X5, null, tfeVar2);
                    view = tfeVar2;
                }
                return ss6.i(view2, view2, -1, -2);
            }
            view = new yka(viewGroup.getContext(), (g59) null);
        }
        view2 = view;
        return ss6.i(view2, view2, -1, -2);
    }
}
