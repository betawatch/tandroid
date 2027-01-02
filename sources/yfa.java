// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yfa extends z79 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ yga r;

    public yfa(yga ygaVar, Context context) {
        this.r = ygaVar;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (this.e) {
            return;
        }
        w9e w9eVar = new w9e();
        g6c s1 = eVar.getMessagesController().s1(F());
        w9eVar.user_id = s1;
        if (s1 instanceof i6c) {
            return;
        }
        w9eVar.limit = 100;
        w9eVar.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(w9eVar, new xfa(this, (byte) 0));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        yga ygaVar = this.r;
        long j = ygaVar.c1;
        return pth.B(j) ? ygaVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        w8d b2;
        return (this.d.isEmpty() || (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) == null || b2.bot || b2.self || hif.z(b2)) ? false : true;
    }

    @Override // d89
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 1;
        }
        int size = arrayList.size();
        if (arrayList.isEmpty()) {
            return size;
        }
        if (G()) {
            size++;
        }
        return !this.h ? size + 1 : size;
    }

    @Override // d89
    public final int d(int i) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 15;
        }
        if (G()) {
            if (i == 0) {
                return 25;
            }
            i--;
        }
        return i < arrayList.size() ? 14 : 16;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof fl6)) {
                ((fl6) view).b(R.drawable.msg_groups_create, 5, md6.a0(null, null, 2131751668, hif.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof ww8) {
            ww8 ww8Var = (ww8) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            ww8Var.v((jlb) arrayList.get(i), null, null, null, false, false);
            ww8Var.P = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ww8 ww8Var;
        yga ygaVar = this.r;
        ave aveVar = ygaVar.u1;
        Context context = this.c;
        if (i == 14) {
            ww8 ww8Var2 = new ww8(context, aveVar);
            ww8Var2.I0 = true;
            ww8Var = ww8Var2;
        } else {
            if (i == 15) {
                pj G = yga.G(6, ygaVar.c1, aveVar, context);
                G.setLayoutParams(new l89(-1, -1));
                return new k79(G);
            }
            if (i != 25) {
                fl4 fl4Var = new fl4(context, aveVar);
                fl4Var.setIsSingleCell(true);
                fl4Var.x = false;
                fl4Var.setViewType(1);
                ww8Var = fl4Var;
            } else {
                fl6 fl6Var = new fl6(context, aveVar);
                fl6Var.a(eve.p6, eve.o6);
                fl6Var.setTextLeft(pm.C);
                ww8Var = fl6Var;
            }
        }
        return tm6.k(ww8Var, ww8Var, -1, -2);
    }
}
