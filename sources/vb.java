// default package

import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb implements yjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ vb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0177, code lost:
    
        if (r5.equals("messageEntityUrl") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0270, code lost:
    
        if (i4h.h(r6) != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0285, code lost:
    
        if (i4h.h(r6) != false) goto L155;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        ?? r3 = 1;
        r3 = true;
        r3 = true;
        r3 = true;
        boolean z = true;
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.1f%%", Float.valueOf(((Integer) obj).intValue() / 10.0f));
            case 1:
                return md6.G(((Integer) obj).intValue(), "Hours", new Object[0]);
            case 2:
                return md6.G(((Integer) obj).intValue(), "Minutes", new Object[0]);
            case 3:
                n57 n57Var = (n57) obj;
                return Boolean.valueOf((n57Var == null || n57Var.V0() == null) ? false : true);
            case 4:
                n57 n57Var2 = (n57) obj;
                return Boolean.valueOf((n57Var2 == null || n57Var2.Q0() == null) ? false : true);
            case 5:
                aoe aoeVar = new aoe();
                aoeVar.password = (wyb) obj;
                return aoeVar;
            case 6:
                yne yneVar = new yne();
                yneVar.password = (wyb) obj;
                return yneVar;
            case 7:
                ioe ioeVar = new ioe();
                ioeVar.wallet = new u6c();
                ioeVar.password = (wyb) obj;
                return ioeVar;
            case 8:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    if (!str.startsWith("tg:")) {
                        break;
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 9:
                String str2 = (String) obj;
                q33 q33Var = a19.D0;
                if (!TextUtils.isEmpty(str2)) {
                    if (!str2.startsWith("tg:")) {
                        break;
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 10:
                View view = (View) obj;
                return Boolean.valueOf(((view instanceof mse) || (view instanceof uba) || (view instanceof vh4) || (view instanceof u85) || (view instanceof wk2) || Objects.equals(view.getTag(), -33024)) ? false : true);
            case 11:
                TLJsonParser tLJsonParser = (TLJsonParser) obj;
                int i = wcc.a;
                String readString = tLJsonParser.readString("_", "");
                readString.getClass();
                switch (readString.hashCode()) {
                    case -1731928199:
                        if (readString.equals("messageEntityPre")) {
                            r3 = 0;
                            break;
                        }
                        r3 = -1;
                        break;
                    case -1731923387:
                        break;
                    case -1686171154:
                        if (readString.equals("messageEntityBotCommand")) {
                            r3 = 2;
                            break;
                        }
                        r3 = -1;
                        break;
                    case -1567478056:
                        if (readString.equals("messageEntityTextUrl")) {
                            r3 = 3;
                            break;
                        }
                        r3 = -1;
                        break;
                    case -629418598:
                        if (readString.equals("messageEntityItalic")) {
                            r3 = 4;
                            break;
                        }
                        r3 = -1;
                        break;
                    case -598493813:
                        if (readString.equals("messageEntityTonAddress")) {
                            r3 = 5;
                            break;
                        }
                        r3 = -1;
                        break;
                    case -572457365:
                        if (readString.equals("messageEntityMentionName")) {
                            r3 = 6;
                            break;
                        }
                        r3 = -1;
                        break;
                    case -434471392:
                        if (readString.equals("messageEntityUnknown")) {
                            r3 = 7;
                            break;
                        }
                        r3 = -1;
                        break;
                    case -342623460:
                        if (readString.equals("messageEntityStrike")) {
                            r3 = 8;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 405366109:
                        if (readString.equals("messageEntityCashtag")) {
                            r3 = 9;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 545648608:
                        if (readString.equals("messageEntityFormattedDate")) {
                            r3 = 10;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 547917218:
                        if (readString.equals("messageEntityHashtag")) {
                            r3 = 11;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 800714688:
                        if (readString.equals("messageEntityMention")) {
                            r3 = 12;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 1207008034:
                        if (readString.equals("messageEntityUnderline")) {
                            r3 = 13;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 1305443450:
                        if (readString.equals("messageEntityDiffDelete")) {
                            r3 = 14;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 1358075333:
                        if (readString.equals("messageEntityDiffReplace")) {
                            r3 = 15;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 1457109384:
                        if (readString.equals("messageEntityDiffInsert")) {
                            r3 = 16;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 1836851321:
                        if (readString.equals("messageEntityBlockquote")) {
                            r3 = 17;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 1856469547:
                        if (readString.equals("messageEntityCustomEmoji")) {
                            r3 = 18;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 2054003442:
                        if (readString.equals("messageEntityEmail")) {
                            r3 = 19;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 2064026820:
                        if (readString.equals("messageEntityPhone")) {
                            r3 = 20;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 2091769942:
                        if (readString.equals("messageEntityBankCard")) {
                            r3 = 21;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 2144381039:
                        if (readString.equals("messageEntityBold")) {
                            r3 = 22;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 2144410583:
                        if (readString.equals("messageEntityCode")) {
                            r3 = 23;
                            break;
                        }
                        r3 = -1;
                        break;
                    case 2146288536:
                        if (readString.equals("messageEntitySpoiler")) {
                            r3 = 24;
                            break;
                        }
                        r3 = -1;
                        break;
                    default:
                        r3 = -1;
                        break;
                }
                switch (r3) {
                    case 0:
                        r1 = new rdc();
                        break;
                    case 1:
                        r1 = new ydc();
                        break;
                    case 2:
                        r1 = new cdc();
                        break;
                    case 3:
                        r1 = new udc();
                        break;
                    case 4:
                        r1 = new mdc();
                        break;
                    case 5:
                        r1 = new vdc();
                        break;
                    case 6:
                        r1 = new odc();
                        break;
                    case 7:
                        r1 = new xdc();
                        break;
                    case 8:
                        r1 = new tdc();
                        break;
                    case 9:
                        r1 = new ddc();
                        break;
                    case 10:
                        r1 = new kdc();
                        break;
                    case 11:
                        r1 = new ldc();
                        break;
                    case 12:
                        r1 = new ndc();
                        break;
                    case 13:
                        r1 = new wdc();
                        break;
                    case 14:
                        r1 = new gdc();
                        break;
                    case 15:
                        r1 = new idc();
                        break;
                    case 16:
                        r1 = new hdc();
                        break;
                    case 17:
                        r1 = new zcc();
                        break;
                    case 18:
                        r1 = new fdc();
                        break;
                    case 19:
                        r1 = new jdc();
                        break;
                    case 20:
                        r1 = new qdc();
                        break;
                    case 21:
                        r1 = new ycc();
                        break;
                    case 22:
                        r1 = new bdc();
                        break;
                    case 23:
                        r1 = new edc();
                        break;
                    case 24:
                        r1 = new sdc();
                        break;
                }
                return (wcc) TLJsonParser.deserialize(r1, tLJsonParser);
            case 12:
                TLJsonParser tLJsonParser2 = (TLJsonParser) obj;
                int i2 = h1d.a;
                return (h1d) TLJsonParser.deserialize("textWithEntities".equals(tLJsonParser2.readString("_")) ? new h1d() : null, tLJsonParser2);
            case 13:
                return Boolean.valueOf(jgf.K(((Integer) obj).intValue()));
            case 14:
                return Boolean.valueOf(szf.F0(szf.y1((String) obj)));
            default:
                return Boolean.valueOf(j3g.t0((String) obj) != null);
        }
    }
}
