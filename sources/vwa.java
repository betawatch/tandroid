// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vwa extends dia {
    public final /* synthetic */ sya U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vwa(sya syaVar, Context context, String str, String str2, trb trbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, trbVar);
        this.U2 = syaVar;
        this.V1 = true;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            e31 j = j();
            if (ik6Var.m() == 1) {
                long j2 = ik6Var.j(0);
                if (j2 == wec.h(this.a).n) {
                    w21 G = j.G(R.raw.saved_messages, 5000, hl.T2(xd6.a0(null, null, 2131748632, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        w21 G2 = j.G(R.raw.forward, 5000, hl.T2(xd6.a0(null, null, 2131748636, tL_forumTopic != null ? tL_forumTopic.title : ef7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        w21 G3 = j.G(R.raw.forward, 5000, hl.T2(xd6.a0(null, null, 2131748636, ef7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                w21 Q = j.Q(R.raw.forward, 36, hl.T2(xd6.G(ik6Var.m(), "LinkSharedToManyChats", Integer.valueOf(ik6Var.m()))));
                Q.s = false;
                Q.u = true;
                Q.j();
            }
            try {
                this.c.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // dia
    public final void N0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            jfb b = view instanceof gia ? lfb.b((gia) view) : null;
            ArrayList arrayList = new ArrayList();
            sya syaVar = this.U2;
            a77 a77Var = syaVar.C2;
            byte b2 = 1;
            if (a77Var != null) {
                arrayList.add(a77Var);
            } else {
                if (!(syaVar.s1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = wec.h(syaVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) syaVar.s1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ef7.s1(syaVar.a).y1(e);
                tL_messageService.from_id = ef7.s1(syaVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(syaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                a77 a77Var2 = new a77(syaVar.a, tL_messageService, false, false);
                a77Var2.K5();
                arrayList.add(a77Var2);
            }
            qfb D = qfb.D(launchActivity, syaVar.a);
            D.S = new bu1(syaVar, D, view, b2);
            D.U(b, zbb.x(arrayList));
        }
    }
}
