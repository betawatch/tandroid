// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xbc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final tbc f = new tbc(this, 0);

    public xbc(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        nh7.a0(i).a.c(new tbc(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        op7.f(this.a).k(op7.e3, new Object[0]);
        e();
    }

    public final void b(TL_update.TL_updateNewAuthorization tL_updateNewAuthorization) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            wbc wbcVar = (wbc) arrayList.get(i);
            if (wbcVar != null && !wbcVar.a && wbcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new wbc(this, tL_updateNewAuthorization));
        }
        op7.f(this.a).k(op7.e3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new wbc(this, tL_updateNewBotConnection));
                op7.f(this.a).k(op7.e3, new Object[0]);
                e();
                d();
                return;
            }
            wbc wbcVar = (wbc) arrayList.get(i);
            if (wbcVar != null && wbcVar.a && wbcVar.c == tL_updateNewBotConnection.bot_id) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final void d() {
        if (this.g) {
            return;
        }
        byte b = 1;
        if (this.d) {
            this.e = true;
        } else {
            this.g = true;
            nh7.a0(this.a).a.c(new tbc(this, b));
        }
    }

    public final void e() {
        tbc tbcVar = this.f;
        hm.r(tbcVar);
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        long j = Long.MAX_VALUE;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j = Math.min(j, ((wbc) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        hm.d3(tbcVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, rfc rfcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        rfc[] rfcVarArr = new rfc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            rfcVarArr[i] = new h42(zArr, i, z, (wbc) arrayList2.get(i));
        }
        Utilities.B(new zc7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) rfcVar, (byte) 24), rfcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((wbc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((wbc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            op7.f(this.a).k(op7.e3, new Object[0]);
            e();
        }
    }
}
