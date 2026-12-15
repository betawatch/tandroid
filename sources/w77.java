// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w77 extends ma4 {
    public final ewa X;
    public final /* synthetic */ d87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w77(d87 d87Var) {
        super(100, false);
        this.Y = d87Var;
        this.X = new ewa();
    }

    @Override // ma4
    public final ewa B1(int i) {
        TLRPC.PhotoSize x;
        t77 t77Var = this.Y.f;
        ewa ewaVar = this.X;
        int i2 = 0;
        ewaVar.c = false;
        if (i == 0) {
            ewaVar.a = this.m;
            ewaVar.b = r0.e.h;
            ewaVar.c = true;
            return ewaVar;
        }
        int i3 = i - 1;
        if (t77Var.I() == null && t77Var.V == null) {
            i = i3;
        }
        ewaVar.a = 0.0f;
        ewaVar.b = 0.0f;
        Object J = t77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = uf4.x(document.thumbs, 90, false, null, false);
                ewaVar.a = x2 != null ? x2.w : 100.0f;
                ewaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        ewaVar.a = documentAttribute.w;
                        ewaVar.b = documentAttribute.h;
                        return ewaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        ewaVar.a = documentAttribute2.w;
                        ewaVar.b = documentAttribute2.h;
                        return ewaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        ewaVar.a = documentAttribute3.w;
                        ewaVar.b = documentAttribute3.h;
                        return ewaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = uf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    ewaVar.a = x.w;
                    ewaVar.b = x.h;
                }
            }
        }
        return ewaVar;
    }

    @Override // mg9
    public final int z() {
        t77 t77Var = this.Y.f;
        return (t77Var.I() == null && t77Var.V == null) ? A() : A() - 1;
    }
}
