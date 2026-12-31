// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv1 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yv1(wi7 wi7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = wi7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nxc nxcVar = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.j0 = null;
                chatActivityEnterView.V0(true);
                ux1 ux1Var = chatActivityEnterView.I0;
                if (ux1Var != null) {
                    ux1Var.setText("");
                }
                vy1 vy1Var = chatActivityEnterView.R3;
                if (vy1Var != null) {
                    vy1Var.K(charSequence, this.c, this.d, this.e, this.b);
                    break;
                }
                break;
            case 1:
                ((wi7) obj2).V0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                break;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof xrd;
                int i = this.d;
                if (z) {
                    xrd xrdVar = (xrd) tLObject;
                    gg7.w1(i).o4(xrdVar.users, false);
                    gg7.w1(i).h4(xrdVar.chats, false);
                    fwc fwcVar = xrdVar.gift;
                    if (fwcVar instanceof nxc) {
                        nxcVar = (nxc) fwcVar;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (nxcVar == null || mz7.p(nxcVar) != z2 || (z2 && j != 0 && roe.c(nxcVar, xk.b).b != j)) {
                    int i2 = this.e + 1;
                    if (i2 < mz7.b.length) {
                        pm.i3(new xv1(i, i2, j, str, z2), r14[i2]);
                        break;
                    }
                }
                if (nxcVar != null) {
                    c.F(i).D().j(nxcVar);
                    l0b.v(i, false).b0(nxcVar);
                    uh9.t0(i, nxcVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yv1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public /* synthetic */ yv1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
