// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xja extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public i1c l;
    public i1c m;
    public ovc n;
    public ovc o;
    public View p;

    public xja(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static xja b(String str) {
        xja xjaVar = new xja(8, false);
        xjaVar.f = str;
        return xjaVar;
    }

    public static xja c(TLRPC.User user, boolean z) {
        xja xjaVar = new xja(3, true);
        xjaVar.c = user;
        xjaVar.d = null;
        xjaVar.j = z;
        return xjaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (xja.class == naVar.getClass()) {
                xja xjaVar = (xja) naVar;
                if (this.j == xjaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, xjaVar.g)) {
                            if ((this.l == null) != (xjaVar.l == null)) {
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
        if (obj == null || xja.class != obj.getClass()) {
            return false;
        }
        xja xjaVar = (xja) obj;
        int i = this.a;
        if (i != xjaVar.a) {
            return false;
        }
        if (i == -1 && this.k != xjaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? im3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = xjaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = xjaVar.d;
                if (inputPeer2 != null) {
                    j = im3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != xjaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, xjaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, xjaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, xjaVar.f) && this.h == xjaVar.h && this.i == xjaVar.i)) {
            return this.a != 10 || this.p == xjaVar.p;
        }
        return false;
    }
}
