// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ydc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final udc f = new udc(this, 0);

    public ydc(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        vi7.a0(i).a.c(new udc(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        nr7.f(this.a).k(nr7.e3, new Object[0]);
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
            xdc xdcVar = (xdc) arrayList.get(i);
            if (xdcVar != null && !xdcVar.a && xdcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new xdc(this, tL_updateNewAuthorization));
        }
        nr7.f(this.a).k(nr7.e3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new xdc(this, tL_updateNewBotConnection));
                nr7.f(this.a).k(nr7.e3, new Object[0]);
                e();
                d();
                return;
            }
            xdc xdcVar = (xdc) arrayList.get(i);
            if (xdcVar != null && xdcVar.a && xdcVar.c == tL_updateNewBotConnection.bot_id) {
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
            vi7.a0(this.a).a.c(new udc(this, b));
        }
    }

    public final void e() {
        udc udcVar = this.f;
        gl.r(udcVar);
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
            j = Math.min(j, ((xdc) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        gl.e3(udcVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, shc shcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        shc[] shcVarArr = new shc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            shcVarArr[i] = new b42(zArr, i, z, (xdc) arrayList2.get(i));
        }
        Utilities.B(new ge7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) shcVar, (byte) 24), shcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((xdc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((xdc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            nr7.f(this.a).k(nr7.e3, new Object[0]);
            e();
        }
    }
}
