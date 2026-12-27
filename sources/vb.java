// default package

import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonParser;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb implements fge {
    public final /* synthetic */ byte a;

    public /* synthetic */ vb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (f31.h(r4) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (f31.h(r4) != false) goto L46;
     */
    @Override // fge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.1f%%", Float.valueOf(((Integer) obj).intValue() / 10.0f));
            case 1:
                return oo6.G(((Integer) obj).intValue(), "Hours", new Object[0]);
            case 2:
                return oo6.G(((Integer) obj).intValue(), "Minutes", new Object[0]);
            case 3:
                hh7 hh7Var = (hh7) obj;
                return Boolean.valueOf((hh7Var == null || hh7Var.V0() == null) ? false : true);
            case 4:
                hh7 hh7Var2 = (hh7) obj;
                return Boolean.valueOf((hh7Var2 == null || hh7Var2.Q0() == null) ? false : true);
            case 5:
                oid oidVar = new oid();
                oidVar.password = (u2c) obj;
                return oidVar;
            case 6:
                mid midVar = new mid();
                midVar.password = (u2c) obj;
                return midVar;
            case 7:
                ajd ajdVar = new ajd();
                ajdVar.wallet = new TL_wallet.inputWalletNew();
                ajdVar.password = (u2c) obj;
                return ajdVar;
            case 8:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    if (!str.startsWith("tg:")) {
                        break;
                    }
                    return Boolean.valueOf(r1);
                }
                r1 = false;
                return Boolean.valueOf(r1);
            case 9:
                String str2 = (String) obj;
                c93 c93Var = yf9.D0;
                if (!TextUtils.isEmpty(str2)) {
                    if (!str2.startsWith("tg:")) {
                        break;
                    }
                    return Boolean.valueOf(r1);
                }
                r1 = false;
                return Boolean.valueOf(r1);
            case 10:
                View view = (View) obj;
                return Boolean.valueOf(((view instanceof ond) || (view instanceof iua) || (view instanceof tp4) || (view instanceof kh5) || (view instanceof tp2) || Objects.equals(view.getTag(), -33024)) ? false : true);
            case 11:
                return TLRPC.TL_textWithEntities.TLJsonDeserialize((TLJsonParser) obj);
            case 12:
                return TLRPC.MessageEntity.TLJsonDeserialize((TLJsonParser) obj);
            case 13:
                return Boolean.valueOf(kce.K(((Integer) obj).intValue()));
            case 14:
                return Boolean.valueOf(bwe.F0(bwe.y1((String) obj)));
            default:
                return Boolean.valueOf(vze.t0((String) obj) != null);
        }
    }
}
