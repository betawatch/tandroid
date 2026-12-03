// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x7a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public aob l;
    public aob m;
    public phc n;
    public phc o;
    public View p;

    public x7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static x7a b(String str) {
        x7a x7aVar = new x7a(8, false);
        x7aVar.f = str;
        return x7aVar;
    }

    public static x7a c(TLRPC.User user, boolean z) {
        x7a x7aVar = new x7a(3, true);
        x7aVar.c = user;
        x7aVar.d = null;
        x7aVar.j = z;
        return x7aVar;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (x7a.class == kaVar.getClass()) {
                x7a x7aVar = (x7a) kaVar;
                if (this.j == x7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, x7aVar.g)) {
                            if ((this.l == null) != (x7aVar.l == null)) {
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
        if (obj == null || x7a.class != obj.getClass()) {
            return false;
        }
        x7a x7aVar = (x7a) obj;
        int i = this.a;
        if (i != x7aVar.a) {
            return false;
        }
        if (i == -1 && this.k != x7aVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? vh3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = x7aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = x7aVar.d;
                if (inputPeer2 != null) {
                    j = vh3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != x7aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, x7aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, x7aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, x7aVar.f) && this.h == x7aVar.h && this.i == x7aVar.i)) {
            return this.a != 10 || this.p == x7aVar.p;
        }
        return false;
    }
}
