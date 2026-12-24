// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yn4 extends na {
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

    public static yn4 b(int i, String str, boolean z) {
        yn4 yn4Var = new yn4(4, false);
        yn4Var.k = i;
        yn4Var.d = str;
        yn4Var.l = z;
        return yn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yn4 c(int i, String str, String str2, boolean z) {
        yn4 yn4Var = new yn4(1, false);
        yn4Var.g = z;
        yn4Var.d = str;
        yn4Var.i = str2;
        yn4Var.j = i;
        return yn4Var;
    }

    public static yn4 d(String str) {
        yn4 yn4Var = new yn4(TextUtils.isEmpty(str) ? 3 : 6, false);
        yn4Var.d = str;
        return yn4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || yn4.class != obj.getClass()) {
                return false;
            }
            yn4 yn4Var = (yn4) obj;
            int i = this.a;
            if (i != yn4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, yn4Var.d) || !TextUtils.equals(this.e, yn4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, yn4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != yn4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != yn4Var.h || !TextUtils.equals(this.i, yn4Var.i) || this.j != yn4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = yn4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = yn4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != yn4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
