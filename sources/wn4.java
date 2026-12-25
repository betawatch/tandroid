// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wn4 extends na {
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

    public static wn4 b(int i, String str, boolean z) {
        wn4 wn4Var = new wn4(4, false);
        wn4Var.k = i;
        wn4Var.d = str;
        wn4Var.l = z;
        return wn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wn4 c(int i, String str, String str2, boolean z) {
        wn4 wn4Var = new wn4(1, false);
        wn4Var.g = z;
        wn4Var.d = str;
        wn4Var.i = str2;
        wn4Var.j = i;
        return wn4Var;
    }

    public static wn4 d(String str) {
        wn4 wn4Var = new wn4(TextUtils.isEmpty(str) ? 3 : 6, false);
        wn4Var.d = str;
        return wn4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || wn4.class != obj.getClass()) {
                return false;
            }
            wn4 wn4Var = (wn4) obj;
            int i = this.a;
            if (i != wn4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, wn4Var.d) || !TextUtils.equals(this.e, wn4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, wn4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != wn4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != wn4Var.h || !TextUtils.equals(this.i, wn4Var.i) || this.j != wn4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = wn4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = wn4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != wn4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
