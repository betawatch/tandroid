// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vj7 {
    public final long a;
    public boolean e;
    public final /* synthetic */ mk7 h;
    public final ArrayList b = new ArrayList();
    public boolean c = true;
    public boolean d = false;
    public int f = -1;
    public int g = -1;

    public vj7(mk7 mk7Var, long j) {
        this.h = mk7Var;
        this.a = j;
    }

    public final void a(final int i, final int i2) {
        if (this.e || i2 <= 0 || i < 0) {
            return;
        }
        if (i2 == this.g && i == this.f) {
            return;
        }
        final byte b = 1;
        this.e = true;
        this.f = i;
        this.g = i2;
        long j = this.a;
        final byte b2 = 0;
        mk7 mk7Var = this.h;
        if (j < 0) {
            k5e k5eVar = new k5e();
            k5eVar.filter = new tic((byte) 0);
            k5eVar.add_offset = i;
            k5eVar.limit = i2;
            k5eVar.offset_id = 0;
            k5eVar.q = "";
            k5eVar.peer = mk7Var.n1(j);
            mk7Var.getConnectionsManager().sendRequest(k5eVar, new RequestDelegate(this) { // from class: uj7
                public final /* synthetic */ vj7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            if (tL_error == null) {
                                qjd qjdVar = (qjd) tLObject;
                                vj7 vj7Var = this.b;
                                vj7Var.h.getMessagesStorage().s1(qjdVar.users, null, true, true);
                                nm.h3(new kr1(vj7Var, qjdVar, i, i2, (byte) 8));
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                ifd ifdVar = (ifd) tLObject;
                                vj7 vj7Var2 = this.b;
                                vj7Var2.h.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                                nm.h3(new kr1(vj7Var2, ifdVar, i, i2, (byte) 9));
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        k2d b22 = mk7Var.b2(Long.valueOf(j));
        if (b22 == null) {
            this.e = false;
            return;
        }
        ybe ybeVar = new ybe();
        ybeVar.offset = i;
        ybeVar.limit = i2;
        ybeVar.max_id = 0L;
        ybeVar.user_id = mk7Var.u1(b22);
        mk7Var.getConnectionsManager().sendRequest(ybeVar, new RequestDelegate(this) { // from class: uj7
            public final /* synthetic */ vj7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        if (tL_error == null) {
                            qjd qjdVar = (qjd) tLObject;
                            vj7 vj7Var = this.b;
                            vj7Var.h.getMessagesStorage().s1(qjdVar.users, null, true, true);
                            nm.h3(new kr1(vj7Var, qjdVar, i, i2, (byte) 8));
                            break;
                        }
                        break;
                    default:
                        if (tL_error == null) {
                            ifd ifdVar = (ifd) tLObject;
                            vj7 vj7Var2 = this.b;
                            vj7Var2.h.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                            nm.h3(new kr1(vj7Var2, ifdVar, i, i2, (byte) 9));
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final void b(int i, boolean z) {
        ArrayList arrayList = this.b;
        int i2 = 0;
        if (arrayList.isEmpty()) {
            a(0, 80);
            return;
        }
        if (i < 0) {
            i += arrayList.size();
        }
        if (i >= arrayList.size()) {
            i -= arrayList.size();
        }
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (arrayList.get(i3) == null) {
                if (z) {
                    while (arrayList.get(i) != null) {
                        i++;
                        if (i >= arrayList.size()) {
                            i = 0;
                        }
                    }
                    while (i2 <= 80) {
                        int i4 = i + i2;
                        if (i4 >= arrayList.size() || arrayList.get(i4) != null) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i2 > 0) {
                        a(i, i2);
                        return;
                    }
                    return;
                }
                while (arrayList.get(i) != null) {
                    i--;
                    if (i < 0) {
                        i = arrayList.size() - 1;
                    }
                }
                while (i2 <= 80) {
                    int i5 = i - i2;
                    if (i5 < 0 || arrayList.get(i5) != null) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    a(i - i2, i2);
                    return;
                }
                return;
            }
        }
    }

    public final void c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                arrayList.add(0, (TLRPC.Photo) arrayList.remove(i));
                g();
                this.h.getNotificationCenter().k(ex7.k3, this);
            }
        }
    }

    public final void d(int i, int i2, qjd qjdVar) {
        boolean z = this.d;
        this.e = false;
        this.d = true;
        this.c = false;
        int max = Math.max(qjdVar.count, qjdVar.photos.size());
        qjdVar.count = max;
        ArrayList arrayList = this.b;
        boolean z2 = max != arrayList.size() || i + i2 > arrayList.size();
        if (!z2) {
            int i3 = 0;
            while (true) {
                if (i3 >= qjdVar.photos.size()) {
                    break;
                }
                int i4 = i + i3;
                if (arrayList.get(i4) != null && ((TLRPC.Photo) arrayList.get(i4)).id != qjdVar.photos.get(i3).id) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        }
        if (z2) {
            arrayList.clear();
            for (int i5 = 0; i5 < qjdVar.count; i5++) {
                int i6 = i5 - i;
                arrayList.add((i6 < 0 || i6 >= qjdVar.photos.size()) ? null : qjdVar.photos.get(i6));
            }
        } else {
            for (int i7 = 0; i7 < qjdVar.photos.size(); i7++) {
                arrayList.set(i + i7, qjdVar.photos.get(i7));
            }
        }
        g();
        this.h.getNotificationCenter().k(ex7.k3, this);
        if (z || i != 0 || i2 >= arrayList.size() || arrayList.size() - i2 <= 80) {
            return;
        }
        a(arrayList.size() - 80, 80);
    }

    public final void e(long j) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(i);
            if (photo != null && photo.id == j) {
                arrayList.remove(i);
                i--;
                z = true;
            }
            i++;
        }
        if (z) {
            g();
            this.h.getNotificationCenter().k(ex7.k3, this);
        }
    }

    public final void f() {
        this.b.clear();
        this.f = -1;
        this.g = -1;
        this.c = true;
        g();
    }

    public final void g() {
        this.h.getMessagesStorage().a.b(new tj7(this, (byte) 1));
    }
}
