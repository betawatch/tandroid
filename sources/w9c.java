// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w9c extends oa {
    public final /* synthetic */ y9c d;

    public w9c(y9c y9cVar) {
        this.d = y9cVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // fg9
    public final int b() {
        return this.d.d.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((x9c) this.d.d.get(i)).a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        String M0;
        y9c y9cVar = this.d;
        ArrayList arrayList = y9cVar.d;
        if (((x9c) arrayList.get(i)).a == 2) {
            z7c z7cVar = (z7c) bh9Var.a;
            long j = y9cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((x9c) arrayList.get(i)).c;
            mf0 mf0Var = z7cVar.b;
            ms4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof ls4)) {
                ((ls4) mf0Var.getImageReceiver().t()).a(vxb.v0(null, vxb.W8, false));
            }
            z7cVar.c.setText(tL_forumTopic.title);
            TextView textView = z7cVar.d;
            ij7 s1 = ij7.s1(wkc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + mx7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? fi6.a0("NotificationsMutedForHint", null, 2131747542, fi6.c0(i2)) : fi6.M0(2131747543, null);
            } else {
                M0 = fi6.M0(2131747498, null);
            }
            textView.setText(M0);
            z7cVar.a = i == arrayList.size() - 1 || ((x9c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            pub pubVar = new pub(viewGroup.getContext());
            pubVar.o(R.drawable.msg_contact_add, fi6.M0(2131747565, null), true);
            pubVar.g(vxb.p6, vxb.o6);
            xyb.h(vxb.X5, null, pubVar);
            view = pubVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            z7c z7cVar = new z7c(context);
            mf0 mf0Var = new mf0(context);
            z7cVar.b = mf0Var;
            z7cVar.addView(mf0Var, x2f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            z7cVar.c = textView;
            zu2.s(textView, vxb.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            z7cVar.addView(textView, x2f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            z7cVar.d = textView2;
            xyb.X(textView2, vxb.s6, null);
            textView2.setTextSize(1, 14.0f);
            z7cVar.addView(textView2, x2f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            xyb.h(vxb.X5, null, z7cVar);
            view = z7cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    pub pubVar2 = new pub(viewGroup.getContext());
                    pubVar2.k(fi6.M0(2131747557, null), false);
                    pubVar2.g(-1, vxb.j7);
                    xyb.h(vxb.X5, null, pubVar2);
                    view = pubVar2;
                }
                return a37.h(view2, view2, -1, -2);
            }
            view = new wla(viewGroup.getContext(), (ms9) null);
        }
        view2 = view;
        return a37.h(view2, view2, -1, -2);
    }
}
