// default package

import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonParser;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_disableBackup;
import org.telegram.tlgen.TLMethod_wallet_exportSecretPhrase;
import org.telegram.tlgen.TLMethod_wallet_replaceWallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb implements lyc {
    public final /* synthetic */ byte a;

    public /* synthetic */ vb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (m31.h(r4) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (m31.h(r4) != false) goto L46;
     */
    @Override // lyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.1f%%", Float.valueOf(((Integer) obj).intValue() / 10.0f));
            case 1:
                return xo6.G(((Integer) obj).intValue(), "Hours", new Object[0]);
            case 2:
                return xo6.G(((Integer) obj).intValue(), "Minutes", new Object[0]);
            case 3:
                fi7 fi7Var = (fi7) obj;
                return Boolean.valueOf((fi7Var == null || fi7Var.V0() == null) ? false : true);
            case 4:
                fi7 fi7Var2 = (fi7) obj;
                return Boolean.valueOf((fi7Var2 == null || fi7Var2.Q0() == null) ? false : true);
            case 5:
                TLMethod_wallet_exportSecretPhrase tLMethod_wallet_exportSecretPhrase = new TLMethod_wallet_exportSecretPhrase();
                tLMethod_wallet_exportSecretPhrase.password = (TLRPC.InputCheckPasswordSRP) obj;
                return tLMethod_wallet_exportSecretPhrase;
            case 6:
                TLMethod_wallet_disableBackup tLMethod_wallet_disableBackup = new TLMethod_wallet_disableBackup();
                tLMethod_wallet_disableBackup.password = (TLRPC.InputCheckPasswordSRP) obj;
                return tLMethod_wallet_disableBackup;
            case 7:
                TLMethod_wallet_replaceWallet tLMethod_wallet_replaceWallet = new TLMethod_wallet_replaceWallet();
                tLMethod_wallet_replaceWallet.wallet = new TL_wallet.inputWalletNew();
                tLMethod_wallet_replaceWallet.password = (TLRPC.InputCheckPasswordSRP) obj;
                return tLMethod_wallet_replaceWallet;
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
                m93 m93Var = eh9.D0;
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
                return Boolean.valueOf(((view instanceof s5c) || (view instanceof qva) || (view instanceof dq4) || (view instanceof vh5) || (view instanceof cq2) || Objects.equals(view.getTag(), -33024)) ? false : true);
            case 11:
                return TLRPC.TL_textWithEntities.TLJsonDeserialize((TLJsonParser) obj);
            case 12:
                return TLRPC.MessageEntity.TLJsonDeserialize((TLJsonParser) obj);
            case 13:
                return Boolean.valueOf(suc.K(((Integer) obj).intValue()));
            case 14:
                return Boolean.valueOf(ied.F0(ied.v1((String) obj)));
            default:
                return Boolean.valueOf(cid.s0((String) obj) != null);
        }
    }
}
