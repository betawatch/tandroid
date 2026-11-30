// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x4a extends ja {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public slb l;
    public slb m;
    public fec n;
    public fec o;
    public View p;

    public x4a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static x4a b(String str) {
        x4a x4aVar = new x4a(8, false);
        x4aVar.f = str;
        return x4aVar;
    }

    public static x4a c(TLRPC.User user, boolean z) {
        x4a x4aVar = new x4a(3, true);
        x4aVar.c = user;
        x4aVar.d = null;
        x4aVar.j = z;
        return x4aVar;
    }

    @Override // ja
    public final boolean a(ja jaVar) {
        if (this != jaVar) {
            if (x4a.class == jaVar.getClass()) {
                x4a x4aVar = (x4a) jaVar;
                if (this.j == x4aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, x4aVar.g)) {
                            if ((this.l == null) != (x4aVar.l == null)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        long m;
        if (this == obj) {
            return true;
        }
        if (obj == null || x4a.class != obj.getClass()) {
            return false;
        }
        x4a x4aVar = (x4a) obj;
        int i = this.a;
        if (i != x4aVar.a) {
            return false;
        }
        if (i == -1 && this.k != x4aVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? fg3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = x4aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = x4aVar.d;
                if (inputPeer2 != null) {
                    j = fg3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != x4aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, x4aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, x4aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, x4aVar.f) && this.h == x4aVar.h && this.i == x4aVar.i)) {
            return this.a != 10 || this.p == x4aVar.p;
        }
        return false;
    }
}
