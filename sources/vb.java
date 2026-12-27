// default package

import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonParser;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb implements rhe {
    public final /* synthetic */ byte a;

    public /* synthetic */ vb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (g31.h(r4) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (g31.h(r4) != false) goto L46;
     */
    @Override // rhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.1f%%", Float.valueOf(((Integer) obj).intValue() / 10.0f));
            case 1:
                return qo6.G(((Integer) obj).intValue(), "Hours", new Object[0]);
            case 2:
                return qo6.G(((Integer) obj).intValue(), "Minutes", new Object[0]);
            case 3:
                vh7 vh7Var = (vh7) obj;
                return Boolean.valueOf((vh7Var == null || vh7Var.V0() == null) ? false : true);
            case 4:
                vh7 vh7Var2 = (vh7) obj;
                return Boolean.valueOf((vh7Var2 == null || vh7Var2.Q0() == null) ? false : true);
            case 5:
                yjd yjdVar = new yjd();
                yjdVar.password = (b4c) obj;
                return yjdVar;
            case 6:
                wjd wjdVar = new wjd();
                wjdVar.password = (b4c) obj;
                return wjdVar;
            case 7:
                kkd kkdVar = new kkd();
                kkdVar.wallet = new TL_wallet.inputWalletNew();
                kkdVar.password = (b4c) obj;
                return kkdVar;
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
                d93 d93Var = zg9.D0;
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
                return Boolean.valueOf(((view instanceof xod) || (view instanceof iva) || (view instanceof up4) || (view instanceof mh5) || (view instanceof up2) || Objects.equals(view.getTag(), -33024)) ? false : true);
            case 11:
                return TLRPC.TL_textWithEntities.TLJsonDeserialize((TLJsonParser) obj);
            case 12:
                return TLRPC.MessageEntity.TLJsonDeserialize((TLJsonParser) obj);
            case 13:
                return Boolean.valueOf(wde.K(((Integer) obj).intValue()));
            case 14:
                return Boolean.valueOf(pxe.F0(pxe.y1((String) obj)));
            default:
                return Boolean.valueOf(k1f.t0((String) obj) != null);
        }
    }
}
