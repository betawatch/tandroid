// default package

import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb implements zjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ vb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (j4h.h(r4) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (j4h.h(r4) != false) goto L46;
     */
    @Override // zjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.1f%%", Float.valueOf(((Integer) obj).intValue() / 10.0f));
            case 1:
                return rf6.G(((Integer) obj).intValue(), "Hours", new Object[0]);
            case 2:
                return rf6.G(((Integer) obj).intValue(), "Minutes", new Object[0]);
            case 3:
                z77 z77Var = (z77) obj;
                return Boolean.valueOf((z77Var == null || z77Var.V0() == null) ? false : true);
            case 4:
                z77 z77Var2 = (z77) obj;
                return Boolean.valueOf((z77Var2 == null || z77Var2.Q0() == null) ? false : true);
            case 5:
                sne sneVar = new sne();
                sneVar.password = (r0c) obj;
                return sneVar;
            case 6:
                qne qneVar = new qne();
                qneVar.password = (r0c) obj;
                return qneVar;
            case 7:
                boe boeVar = new boe();
                boeVar.wallet = new k8c();
                boeVar.password = (r0c) obj;
                return boeVar;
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
                t43 t43Var = l49.D0;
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
                return Boolean.valueOf(((view instanceof hse) || (view instanceof iga) || (view instanceof oj4) || (view instanceof qa5) || (view instanceof sl2) || Objects.equals(view.getTag(), -33024)) ? false : true);
            case 11:
                return TLRPC.TL_textWithEntities.TLJsonDeserialize((TLJsonParser) obj);
            case 12:
                return fec.TLJsonDeserialize((TLJsonParser) obj);
            case 13:
                return Boolean.valueOf(kgf.K(((Integer) obj).intValue()));
            case 14:
                return Boolean.valueOf(wzf.E0(wzf.y1((String) obj)));
            default:
                return Boolean.valueOf(m3g.s0((String) obj) != null);
        }
    }
}
