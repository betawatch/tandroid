// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xpa extends be9 {
    public final Context c;
    public final int d;
    public final nvb e;
    public final vpa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public tna r;
    public final /* synthetic */ oqa s;

    public xpa(oqa oqaVar, Context context, int i, nvb nvbVar) {
        this.s = oqaVar;
        this.c = context;
        this.d = i;
        this.e = nvbVar;
        this.f = new vpa(this, i, nvbVar);
        E();
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            k97 k97Var = (k97) c.get(i2);
            if (k97Var.X != i) {
                int i3 = k97Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = fg6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                k97 k97Var2 = new k97(this.d, tL_message, false, false);
                k97Var2.D = 10;
                k97Var2.U = 1;
                k97Var2.l0 = true;
                arrayList.add(k97Var2);
                i = k97Var.X;
            }
            arrayList.add(k97Var);
        }
    }

    @Override // ie9
    public final int b() {
        return this.n.size();
    }

    @Override // ie9
    public final int d(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.n;
        if (i < arrayList.size()) {
            return ((k97) arrayList.get(i)).U;
        }
        return 0;
    }

    @Override // ie9
    public final void f() {
        E();
        super.f();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                k97 k97Var = (k97) arrayList.get(i);
                int i2 = ef9Var.f;
                View view = ef9Var.a;
                if (i2 == 0) {
                    ((qd2) view).w3(k97Var, null, false, false, false, false);
                } else {
                    ((km1) view).setMessageObject(k97Var);
                }
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return new md9(new km1(this.e, this.c, false));
        }
        nvb nvbVar = this.e;
        wpa wpaVar = new wpa(this.c, this.d, false, null, nvbVar);
        wpaVar.setDelegate(this.f);
        return new md9(wpaVar);
    }
}
