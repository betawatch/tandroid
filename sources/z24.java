// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z24 extends t84 {
    public final kpa X;
    public final /* synthetic */ t34 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z24(t34 t34Var) {
        super(100, true);
        this.Y = t34Var;
        this.X = new kpa();
        this.O = new as1(this, (byte) 5);
    }

    @Override // t84
    public final kpa B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        t34 t34Var = this.Y;
        y24 y24Var = t34Var.k0;
        aa9 adapter = t34Var.i0.getAdapter();
        y24 y24Var2 = t34Var.o0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter != y24Var2) {
            if (y24Var.y.isEmpty()) {
                arrayList = null;
                return D1(document2, arrayList);
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) y24Var.y.get(i);
            document = botInlineResult.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                TLRPC.WebDocument webDocument = botInlineResult.content;
                if (webDocument != null) {
                    arrayList2 = webDocument.attributes;
                } else {
                    TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                    if (webDocument2 != null) {
                        arrayList2 = webDocument2.attributes;
                    }
                }
            }
            arrayList = arrayList2;
            document2 = document;
            return D1(document2, arrayList);
        }
        int i2 = y24Var2.I;
        if (i <= i2) {
            if (i == i2) {
                return null;
            }
            document2 = (TLRPC.Document) t34Var.j1.get(i);
            arrayList = document2.attributes;
            return D1(document2, arrayList);
        }
        TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) y24Var2.y.get((i - i2) - 1);
        document = botInlineResult2.document;
        if (document != null) {
            arrayList2 = document.attributes;
        } else {
            TLRPC.WebDocument webDocument3 = botInlineResult2.content;
            if (webDocument3 != null) {
                arrayList2 = webDocument3.attributes;
            } else {
                TLRPC.WebDocument webDocument4 = botInlineResult2.thumb;
                if (webDocument4 != null) {
                    arrayList2 = webDocument4.attributes;
                }
            }
        }
        arrayList = arrayList2;
        document2 = document;
        return D1(document2, arrayList);
    }

    public final kpa D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize w;
        int i;
        int i2;
        kpa kpaVar = this.X;
        kpaVar.b = 100.0f;
        kpaVar.a = 100.0f;
        if (document != null && (w = ad4.w(document.thumbs, 90, false, null, false)) != null && (i = w.w) != 0 && (i2 = w.h) != 0) {
            kpaVar.a = i;
            kpaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kpaVar.a = documentAttribute.w;
                    kpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kpaVar;
    }

    @Override // ia9
    public final int z() {
        t34 t34Var = this.Y;
        aa9 adapter = t34Var.i0.getAdapter();
        y24 y24Var = t34Var.k0;
        if (adapter == y24Var && y24Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
