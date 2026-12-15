// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z77 extends oa4 {
    public final hwa X;
    public final /* synthetic */ g87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z77(g87 g87Var) {
        super(100, false);
        this.Y = g87Var;
        this.X = new hwa();
    }

    @Override // oa4
    public final hwa B1(int i) {
        TLRPC.PhotoSize x;
        w77 w77Var = this.Y.f;
        hwa hwaVar = this.X;
        int i2 = 0;
        hwaVar.c = false;
        if (i == 0) {
            hwaVar.a = this.m;
            hwaVar.b = r0.e.h;
            hwaVar.c = true;
            return hwaVar;
        }
        int i3 = i - 1;
        if (w77Var.I() == null && w77Var.V == null) {
            i = i3;
        }
        hwaVar.a = 0.0f;
        hwaVar.b = 0.0f;
        Object J = w77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = wf4.x(document.thumbs, 90, false, null, false);
                hwaVar.a = x2 != null ? x2.w : 100.0f;
                hwaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        hwaVar.a = documentAttribute.w;
                        hwaVar.b = documentAttribute.h;
                        return hwaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        hwaVar.a = documentAttribute2.w;
                        hwaVar.b = documentAttribute2.h;
                        return hwaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        hwaVar.a = documentAttribute3.w;
                        hwaVar.b = documentAttribute3.h;
                        return hwaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = wf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    hwaVar.a = x.w;
                    hwaVar.b = x.h;
                }
            }
        }
        return hwaVar;
    }

    @Override // pg9
    public final int z() {
        w77 w77Var = this.Y.f;
        return (w77Var.I() == null && w77Var.V == null) ? A() : A() - 1;
    }
}
