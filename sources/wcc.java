// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wcc extends oa {
    public final /* synthetic */ ycc d;

    public wcc(ycc yccVar) {
        this.d = yccVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // gi9
    public final int b() {
        return this.d.d.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((xcc) this.d.d.get(i)).a;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        String M0;
        ycc yccVar = this.d;
        ArrayList arrayList = yccVar.d;
        if (((xcc) arrayList.get(i)).a == 2) {
            zac zacVar = (zac) cj9Var.a;
            long j = yccVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((xcc) arrayList.get(i)).c;
            mf0 mf0Var = zacVar.b;
            ps4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().s() instanceof os4)) {
                ((os4) mf0Var.getImageReceiver().s()).a(p0c.v0(null, p0c.W8, false));
            }
            zacVar.c.setText(tL_forumTopic.title);
            TextView textView = zacVar.d;
            pk7 u1 = pk7.u1(znc.t0);
            long j2 = tL_forumTopic.id;
            if (u1.getMessagesController().r2(j, j2, null)) {
                int i2 = u1.Z3.getInt("notifyuntil_" + vy7.p(j, j2, false), 0);
                M0 = i2 >= u1.getConnectionsManager().getCurrentTime() ? wi6.a0("NotificationsMutedForHint", null, 2131747493, wi6.c0(i2)) : wi6.M0(2131747494, null);
            } else {
                M0 = wi6.M0(2131747449, null);
            }
            textView.setText(M0);
            zacVar.a = i == arrayList.size() - 1 || ((xcc) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            gxb gxbVar = new gxb(viewGroup.getContext());
            gxbVar.o(R.drawable.msg_contact_add, wi6.M0(2131747516, null), true);
            gxbVar.g(p0c.p6, p0c.o6);
            r1c.h(p0c.X5, null, gxbVar);
            view = gxbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            zac zacVar = new zac(context);
            mf0 mf0Var = new mf0(context);
            zacVar.b = mf0Var;
            zacVar.addView(mf0Var, n6f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            zacVar.c = textView;
            xu2.s(textView, p0c.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            zacVar.addView(textView, n6f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            zacVar.d = textView2;
            r1c.X(textView2, p0c.s6, null);
            textView2.setTextSize(1, 14.0f);
            zacVar.addView(textView2, n6f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            r1c.h(p0c.X5, null, zacVar);
            view = zacVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    gxb gxbVar2 = new gxb(viewGroup.getContext());
                    gxbVar2.k(wi6.M0(2131747508, null), false);
                    gxbVar2.g(-1, p0c.j7);
                    r1c.h(p0c.X5, null, gxbVar2);
                    view = gxbVar2;
                }
                return j47.h(view2, view2, -1, -2);
            }
            view = new aoa(viewGroup.getContext(), (nu9) null);
        }
        view2 = view;
        return j47.h(view2, view2, -1, -2);
    }
}
