// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xf2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        yu1 yu1Var = (yu1) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ov1 ov1Var = yu1Var.a;
        i = ((e) ov1Var).currentAccount;
        ij.q0(oca.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, ov1Var.j7(), ov1Var.y5), null, ov1Var);
    }

    private final void b() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        zy1 zy1Var = (zy1) this.d;
        int i = ChatActivityEnterView.X7;
        zy1Var.run();
        s4f.c(chatActivityEnterView.R, this.b);
    }

    private final void c() {
        j22 j22Var = (j22) this.c;
        sed I = ij.I(j22Var.getContext(), this.b, new l02(j22Var, (byte) 17), (atb) this.d);
        j22Var.n1 = I != null ? (yx0) I.a : null;
    }

    private final void d() {
        z62 z62Var;
        b72 b72Var = (b72) this.c;
        z62 z62Var2 = (z62) this.d;
        c72 c72Var = b72Var.Q;
        if (!c72Var.K.J1 && b72Var.E == this.b && (z62Var = b72Var.G) == z62Var2) {
            c72Var.V = z62Var;
            c72Var.b0 = z62Var.a.a;
            c72Var.W = false;
            b72Var.H = 0.0f;
            b72Var.invalidate();
            ValueAnimator valueAnimator = c72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            c72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new x62(b72Var, (byte) 1));
            c72Var.a0.setDuration(200L);
            c72Var.a0.start();
            z62 z62Var3 = c72Var.V;
            RectF e = z62Var3.e(z62Var3.c());
            RectF b = c72Var.V.b();
            c72Var.S = (((c72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            c72Var.R = (c72Var.Q - e.top) / e.height();
            c72Var.T = b.width();
            c72Var.U = b.height();
            try {
                c72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        eh2 eh2Var = (eh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        eh2Var.getMessagesController().d0(eh2Var.N, user);
        eh2Var.z0(this.b);
        if (eh2Var.n == null || user == null || !p31.a(eh2Var)) {
            return;
        }
        p31.D(eh2Var, user, eh2Var.n.title).j();
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        uh3 uh3Var = (uh3) this.c;
        th3 th3Var = (th3) this.d;
        ebb ebbVar = uh3Var.s;
        ArrayList arrayList = uh3Var.y;
        yk3 yk3Var = uh3Var.f0;
        if (yk3Var == null || yk3Var.getParentActivity() == null) {
            return;
        }
        int i = th3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((rh3) arrayList.get(i2)).c;
            if (j != dgc.h(uh3Var.f).n && ebbVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (th3Var.G && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(th3Var.F));
            z3 = false;
            z2 = true;
        } else if (th3Var.G || !ebbVar.K(th3Var.F)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (ebbVar.J(((rh3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((rh3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((rh3) arrayList.get(i4)).c;
                if (!th3Var.G && ebbVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == th3Var.F) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        ohb orCreateStoryViewer = yk3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new ht((Object) uh3Var, this.b, (byte) 13));
        Context context = uh3Var.getContext();
        mbb a = mbb.a(uh3Var.h);
        a.e = new f51((byte) 4, uh3Var, z2);
        a.f = uh3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void g() {
        yk3 yk3Var = (yk3) this.c;
        x30 x30Var = (x30) this.d;
        if (yk3Var.H.bot_admin_rights == null) {
            x30Var.run();
        } else {
            yk3Var.getMessagesController().d5(-this.b, yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I)), yk3Var.H.bot_admin_rights, null, false, yk3Var, true, true, null, x30Var, new ku2(x30Var, (byte) 24));
        }
    }

    private final void h() {
        m05 m05Var = (m05) this.c;
        vhc vhcVar = (vhc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        m05Var.dismiss();
        if (vhcVar != null) {
            vhcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        jc5 jc5Var = (jc5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        jc5Var.getClass();
        TLRPC.Update update = updates.update;
        int i = 0;
        if (update instanceof TL_update.TL_updateNewMessage) {
            TLRPC.Message message = ((TL_update.TL_updateNewMessage) update).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (update instanceof TL_update.TL_updateMessageID) {
            i = ((TL_update.TL_updateMessageID) update).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                TLRPC.Update update2 = updates.updates.get(i2);
                if (update2 instanceof TL_update.TL_updateNewMessage) {
                    TLRPC.Message message2 = ((TL_update.TL_updateNewMessage) update2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (update2 instanceof TL_update.TL_updateMessageID) {
                        i = ((TL_update.TL_updateMessageID) update2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        yd2 yd2Var = jc5Var.P2;
        if (yd2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = yd2Var.k;
        Long valueOf = Long.valueOf(this.b);
        xd2 xd2Var = new xd2();
        xd2Var.a = i;
        xd2Var.b = true;
        xd2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, xd2Var);
        jc5Var.y0(true);
    }

    private final void j() {
        ((kz5) this.c).Gd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            ov1 ga = ov1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = fg7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                gl.e3(new a46(ga, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        l46 l46Var = (l46) this.d;
        String str = LaunchActivity.C1;
        gl.d3(new uv5(launchActivity, vi7.a0(launchActivity.P).i0(this.b), l46Var, (byte) 9));
    }

    private final void m() {
        ag6 ag6Var = (ag6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (ag6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            byte b = 0;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            ag6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            ag6Var.getMessagesController().j4(messages_messages.users, false);
            ag6Var.getMessagesController().c4(messages_messages.chats, false);
            fl6 fl6Var = ag6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            fl6Var.k(j, arrayList);
            ag6Var.getNotificationCenter().k(or7.I4, Long.valueOf(j));
            ag6Var.k0(messages_messages.messages);
            ag6Var.getLocationController().j(ag6Var.m0);
            if (ag6Var.Q0 == null) {
                jf6 jf6Var = new jf6(ag6Var, b);
                ag6Var.Q0 = jf6Var;
                gl.e3(jf6Var, 5000L);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instructions count: 1950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xf2.run():void");
    }

    public /* synthetic */ xf2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
