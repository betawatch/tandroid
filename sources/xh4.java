// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xh4 extends ka {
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

    public static xh4 b(int i, String str, boolean z) {
        xh4 xh4Var = new xh4(4, false);
        xh4Var.k = i;
        xh4Var.d = str;
        xh4Var.l = z;
        return xh4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static xh4 c(int i, String str, String str2, boolean z) {
        xh4 xh4Var = new xh4(1, false);
        xh4Var.g = z;
        xh4Var.d = str;
        xh4Var.i = str2;
        xh4Var.j = i;
        return xh4Var;
    }

    public static xh4 d(String str) {
        xh4 xh4Var = new xh4(TextUtils.isEmpty(str) ? 3 : 6, false);
        xh4Var.d = str;
        return xh4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || xh4.class != obj.getClass()) {
                return false;
            }
            xh4 xh4Var = (xh4) obj;
            int i = this.a;
            if (i != xh4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, xh4Var.d) || !TextUtils.equals(this.e, xh4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, xh4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != xh4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != xh4Var.h || !TextUtils.equals(this.i, xh4Var.i) || this.j != xh4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = xh4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = xh4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != xh4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
