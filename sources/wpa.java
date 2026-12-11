// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wpa extends xe9 {
    public final Context c;
    public final g3a e;
    public vpa f;
    public final TLRPC.Chat n;
    public final /* synthetic */ era s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public wpa(era eraVar, Context context) {
        this.s = eraVar;
        this.c = context;
        g3a g3aVar = new g3a(true);
        this.e = g3aVar;
        g3aVar.a = new upa(this);
        this.n = eraVar.G1.f();
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final TLObject E(int i) {
        g3a g3aVar = this.e;
        int size = g3aVar.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) g3aVar.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, ve2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.s.n0;
            if (i >= ypaVarArr.length) {
                break;
            }
            if (ypaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        cr3 cr3Var = Utilities.g;
        vpa vpaVar = new vpa(this, str, b);
        this.f = vpaVar;
        cr3Var.c(vpaVar, 300L);
    }

    @Override // df9
    public final int b() {
        return this.h;
    }

    @Override // df9
    public final int d(int i) {
        return 22;
    }

    @Override // df9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            era eraVar = this.s;
            if (eraVar.Y0) {
                ypa ypaVar = eraVar.n0[0];
                if (ypaVar.F == 7 && ypaVar.h.getAdapter() != this) {
                    eraVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        era eraVar = this.s;
        e eVar = eraVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(ca7.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        rjc.p(X1);
        g3a g3aVar = this.e;
        g3aVar.g.size();
        String str = g3aVar.n;
        if (str != null) {
            String r = rjc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int B1 = am.B1(r, str);
            if (B1 != -1) {
                spannableStringBuilder.setSpan(new pr4(jwb.q6, eraVar.I1), B1, str.length() + B1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ip6 ip6Var = (ip6) view;
            ip6Var.setTag(Integer.valueOf(i));
            ip6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        era eraVar = this.s;
        ip6 ip6Var = new ip6(this.c, 9, 5, true, eraVar.I1);
        hxb.h(jwb.d6, eraVar.I1, ip6Var);
        ip6Var.setDelegate(new upa(this));
        return new ie9(ip6Var);
    }
}
