// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zgc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final vgc f = new vgc(this, 0);

    public zgc(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        zk7.a0(i).a.b(new vgc(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        ru7.f(this.a).k(ru7.g3, new Object[0]);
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
            ygc ygcVar = (ygc) arrayList.get(i);
            if (ygcVar != null && !ygcVar.a && ygcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new ygc(this, tL_updateNewAuthorization));
        }
        ru7.f(this.a).k(ru7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new ygc(this, tL_updateNewBotConnection));
                ru7.f(this.a).k(ru7.g3, new Object[0]);
                e();
                d();
                return;
            }
            ygc ygcVar = (ygc) arrayList.get(i);
            if (ygcVar != null && ygcVar.a && ygcVar.c == tL_updateNewBotConnection.bot_id) {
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
            zk7.a0(this.a).a.b(new vgc(this, b));
        }
    }

    public final void e() {
        vgc vgcVar = this.f;
        am.r(vgcVar);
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
            j = Math.min(j, ((ygc) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        am.g3(vgcVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, xkc xkcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        xkc[] xkcVarArr = new xkc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            xkcVarArr[i] = new t42(zArr, i, z, (ygc) arrayList2.get(i));
        }
        Utilities.B(new ig7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) xkcVar, (byte) 24), xkcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((ygc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((ygc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            ru7.f(this.a).k(ru7.g3, new Object[0]);
            e();
        }
    }
}
