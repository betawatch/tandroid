// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wra extends zf9 {
    public final Context c;
    public final int d;
    public final rxb e;
    public final ura f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public qpa r;
    public final /* synthetic */ nsa s;

    public wra(nsa nsaVar, Context context, int i, rxb rxbVar) {
        this.s = nsaVar;
        this.c = context;
        this.d = i;
        this.e = rxbVar;
        this.f = new ura(this, i, rxbVar);
        E();
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            xa7 xa7Var = (xa7) c.get(i2);
            if (xa7Var.X != i) {
                int i3 = xa7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = fi6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                xa7 xa7Var2 = new xa7(this.d, tL_message, false, false);
                xa7Var2.D = 10;
                xa7Var2.U = bc2.b;
                xa7Var2.l0 = true;
                arrayList.add(xa7Var2);
                i = xa7Var.X;
            }
            arrayList.add(xa7Var);
        }
    }

    @Override // fg9
    public final int b() {
        return this.n.size();
    }

    @Override // fg9
    public final int d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                return bc2.c((xa7) arrayList.get(i)).ordinal();
            }
        }
        bc2 bc2Var = bc2.a;
        return 0;
    }

    @Override // fg9
    public final void f() {
        E();
        super.f();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                xa7 xa7Var = (xa7) arrayList.get(i);
                bc2 bc2Var = bc2.M[bh9Var.f];
                bc2 bc2Var2 = bc2.a;
                View view = bh9Var.a;
                if (bc2Var == bc2Var2) {
                    ((yd2) view).A3(xa7Var, null, false, false, false, false);
                } else {
                    ((lm1) view).setMessageObject(xa7Var);
                }
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        bc2 bc2Var = bc2.M[i];
        if (bc2Var != bc2.a) {
            return new kf9(lm1.D(this.c, bc2Var, false, this.e));
        }
        rxb rxbVar = this.e;
        vra vraVar = new vra(this.c, this.d, false, null, rxbVar);
        vraVar.setDelegate(this.f);
        return new kf9(vraVar);
    }
}
