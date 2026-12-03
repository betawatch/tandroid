// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w7a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public znb l;
    public znb m;
    public ohc n;
    public ohc o;
    public View p;

    public w7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static w7a b(String str) {
        w7a w7aVar = new w7a(8, false);
        w7aVar.f = str;
        return w7aVar;
    }

    public static w7a c(TLRPC.User user, boolean z) {
        w7a w7aVar = new w7a(3, true);
        w7aVar.c = user;
        w7aVar.d = null;
        w7aVar.j = z;
        return w7aVar;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (w7a.class == kaVar.getClass()) {
                w7a w7aVar = (w7a) kaVar;
                if (this.j == w7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, w7aVar.g)) {
                            if ((this.l == null) != (w7aVar.l == null)) {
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
        if (obj == null || w7a.class != obj.getClass()) {
            return false;
        }
        w7a w7aVar = (w7a) obj;
        int i = this.a;
        if (i != w7aVar.a) {
            return false;
        }
        if (i == -1 && this.k != w7aVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? uh3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = w7aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = w7aVar.d;
                if (inputPeer2 != null) {
                    j = uh3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != w7aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, w7aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, w7aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, w7aVar.f) && this.h == w7aVar.h && this.i == w7aVar.i)) {
            return this.a != 10 || this.p == w7aVar.p;
        }
        return false;
    }
}
