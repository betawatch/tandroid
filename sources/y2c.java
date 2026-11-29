// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y2c extends la {
    public final /* synthetic */ a3c d;

    public y2c(a3c a3cVar) {
        this.d = a3cVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // aa9
    public final int b() {
        return this.d.d.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((z2c) this.d.d.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String M0;
        a3c a3cVar = this.d;
        ArrayList arrayList = a3cVar.d;
        if (((z2c) arrayList.get(i)).a == 2) {
            z0c z0cVar = (z0c) xa9Var.a;
            long j = a3cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((z2c) arrayList.get(i)).c;
            df0 df0Var = z0cVar.b;
            up4.q(df0Var, tL_forumTopic, false, false, null);
            if (df0Var != null && df0Var.getImageReceiver() != null && (df0Var.getImageReceiver().t() instanceof tp4)) {
                ((tp4) df0Var.getImageReceiver().t()).a(brb.w0(null, brb.c9, false));
            }
            z0cVar.c.setText(tL_forumTopic.title);
            TextView textView = z0cVar.d;
            ye7 t1 = ye7.t1(aec.t0);
            long j2 = tL_forumTopic.id;
            if (t1.getMessagesController().q2(j, j2, null)) {
                int i2 = t1.X3.getInt("notifyuntil_" + nr7.p(j, j2, false), 0);
                M0 = i2 >= t1.getConnectionsManager().getCurrentTime() ? nd6.a0("NotificationsMutedForHint", null, 2131747595, nd6.c0(i2)) : nd6.M0(2131747596, null);
            } else {
                M0 = nd6.M0(2131747551, null);
            }
            textView.setText(M0);
            z0cVar.a = i == arrayList.size() - 1 || ((z2c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            tnb tnbVar = new tnb(viewGroup.getContext());
            tnbVar.o(R.drawable.msg_contact_add, nd6.M0(2131747618, null), true);
            tnbVar.g(brb.v6, brb.u6);
            asb.h(brb.d6, null, tnbVar);
            view = tnbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            z0c z0cVar = new z0c(context);
            df0 df0Var = new df0(context);
            z0cVar.b = df0Var;
            z0cVar.addView(df0Var, dve.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            z0cVar.c = textView;
            te4.w(textView, brb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            z0cVar.addView(textView, dve.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            z0cVar.d = textView2;
            asb.X(textView2, brb.y6, null);
            textView2.setTextSize(1, 14.0f);
            z0cVar.addView(textView2, dve.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            asb.h(brb.d6, null, z0cVar);
            view = z0cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    tnb tnbVar2 = new tnb(viewGroup.getContext());
                    tnbVar2.k(nd6.M0(2131747610, null), false);
                    tnbVar2.g(-1, brb.p7);
                    asb.h(brb.d6, null, tnbVar2);
                    view = tnbVar2;
                }
                return ow6.h(view2, view2, -1, -2);
            }
            view = new kfa(viewGroup.getContext(), (mk9) null);
        }
        view2 = view;
        return ow6.h(view2, view2, -1, -2);
    }
}
