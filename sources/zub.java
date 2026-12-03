// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zub {
    public final String a;
    public final String b;

    public zub(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(zub zubVar, zub zubVar2) {
        if (zubVar == zubVar2) {
            return true;
        }
        if (zubVar == null || zubVar2 == null) {
            return false;
        }
        return zubVar.equals(zubVar2);
    }

    public static zub c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new zub(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new zub(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static zub d(String str) {
        return new zub(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zub)) {
            return false;
        }
        zub zubVar = (zub) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = zubVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, zubVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
