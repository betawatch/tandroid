// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wh4 extends ka {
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

    public static wh4 b(int i, String str, boolean z) {
        wh4 wh4Var = new wh4(4, false);
        wh4Var.k = i;
        wh4Var.d = str;
        wh4Var.l = z;
        return wh4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wh4 c(int i, String str, String str2, boolean z) {
        wh4 wh4Var = new wh4(1, false);
        wh4Var.g = z;
        wh4Var.d = str;
        wh4Var.i = str2;
        wh4Var.j = i;
        return wh4Var;
    }

    public static wh4 d(String str) {
        wh4 wh4Var = new wh4(TextUtils.isEmpty(str) ? 3 : 6, false);
        wh4Var.d = str;
        return wh4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || wh4.class != obj.getClass()) {
                return false;
            }
            wh4 wh4Var = (wh4) obj;
            int i = this.a;
            if (i != wh4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, wh4Var.d) || !TextUtils.equals(this.e, wh4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, wh4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != wh4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != wh4Var.h || !TextUtils.equals(this.i, wh4Var.i) || this.j != wh4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = wh4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = wh4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != wh4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
