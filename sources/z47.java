// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z47 extends x84 {
    public final pra X;
    public final /* synthetic */ g57 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z47(g57 g57Var) {
        super(100, false);
        this.Y = g57Var;
        this.X = new pra();
    }

    @Override // x84
    public final pra B1(int i) {
        TLRPC.PhotoSize x;
        w47 w47Var = this.Y.f;
        pra praVar = this.X;
        int i2 = 0;
        praVar.c = false;
        if (i == 0) {
            praVar.a = this.m;
            praVar.b = r0.e.h;
            praVar.c = true;
            return praVar;
        }
        int i3 = i - 1;
        if (w47Var.I() == null && w47Var.V == null) {
            i = i3;
        }
        praVar.a = 0.0f;
        praVar.b = 0.0f;
        Object J = w47Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = vd4.x(document.thumbs, 90, false, null, false);
                praVar.a = x2 != null ? x2.w : 100.0f;
                praVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        praVar.a = documentAttribute.w;
                        praVar.b = documentAttribute.h;
                        return praVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        praVar.a = documentAttribute2.w;
                        praVar.b = documentAttribute2.h;
                        return praVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        praVar.a = documentAttribute3.w;
                        praVar.b = documentAttribute3.h;
                        return praVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = vd4.x(photo.sizes, gl.Z0(false), false, null, false)) != null) {
                    praVar.a = x.w;
                    praVar.b = x.h;
                }
            }
        }
        return praVar;
    }

    @Override // jc9
    public final int z() {
        w47 w47Var = this.Y.f;
        return (w47Var.I() == null && w47Var.V == null) ? A() : A() - 1;
    }
}
