// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class y47 extends w84 {
    public final qra X;
    public final /* synthetic */ f57 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y47(f57 f57Var) {
        super(100, false);
        this.Y = f57Var;
        this.X = new qra();
    }

    @Override // w84
    public final qra B1(int i) {
        TLRPC.PhotoSize x;
        v47 v47Var = this.Y.f;
        qra qraVar = this.X;
        int i2 = 0;
        qraVar.c = false;
        if (i == 0) {
            qraVar.a = this.m;
            qraVar.b = r0.e.h;
            qraVar.c = true;
            return qraVar;
        }
        int i3 = i - 1;
        if (v47Var.I() == null && v47Var.V == null) {
            i = i3;
        }
        qraVar.a = 0.0f;
        qraVar.b = 0.0f;
        Object J = v47Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = ud4.x(document.thumbs, 90, false, null, false);
                qraVar.a = x2 != null ? x2.w : 100.0f;
                qraVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        qraVar.a = documentAttribute.w;
                        qraVar.b = documentAttribute.h;
                        return qraVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        qraVar.a = documentAttribute2.w;
                        qraVar.b = documentAttribute2.h;
                        return qraVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        qraVar.a = documentAttribute3.w;
                        qraVar.b = documentAttribute3.h;
                        return qraVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = ud4.x(photo.sizes, gl.Z0(false), false, null, false)) != null) {
                    qraVar.a = x.w;
                    qraVar.b = x.h;
                }
            }
        }
        return qraVar;
    }

    @Override // kc9
    public final int z() {
        v47 v47Var = this.Y.f;
        return (v47Var.I() == null && v47Var.V == null) ? A() : A() - 1;
    }
}
