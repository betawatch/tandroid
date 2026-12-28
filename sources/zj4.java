// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zj4 extends la {
    public View.OnClickListener c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public long h;
    public String i;
    public short j;
    public int k;
    public boolean l;
    public TL_chatlists.TL_exportedChatlistInvite m;

    public static zj4 b(int i, String str, boolean z) {
        zj4 zj4Var = new zj4(4, false);
        zj4Var.k = i;
        zj4Var.d = str;
        zj4Var.l = z;
        return zj4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zj4 c(int i, String str, String str2, boolean z) {
        zj4 zj4Var = new zj4(1, false);
        zj4Var.g = z;
        zj4Var.d = str;
        zj4Var.i = str2;
        zj4Var.j = i;
        return zj4Var;
    }

    public static zj4 d(String str) {
        zj4 zj4Var = new zj4(TextUtils.isEmpty(str) ? 3 : 6, false);
        zj4Var.d = str;
        return zj4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || zj4.class != obj.getClass()) {
                return false;
            }
            zj4 zj4Var = (zj4) obj;
            int i = this.a;
            if (i != zj4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, zj4Var.d) || !TextUtils.equals(this.e, zj4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, zj4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != zj4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != zj4Var.h || !TextUtils.equals(this.i, zj4Var.i) || this.j != zj4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = zj4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = zj4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != zj4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
