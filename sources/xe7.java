// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xe7 extends we4 {
    public final v5b X;
    public final /* synthetic */ df7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe7(df7 df7Var) {
        super(100, false);
        this.Y = df7Var;
        this.X = new v5b();
    }

    @Override // we4
    public final v5b B1(int i) {
        TLRPC.PhotoSize y;
        ue7 ue7Var = this.Y.f;
        v5b v5bVar = this.X;
        int i2 = 0;
        v5bVar.c = false;
        if (i == 0) {
            v5bVar.a = this.m;
            v5bVar.b = r0.e.h;
            v5bVar.c = true;
            return v5bVar;
        }
        int i3 = i - 1;
        if (ue7Var.I() == null && ue7Var.Y == null) {
            i = i3;
        }
        v5bVar.a = 0.0f;
        v5bVar.b = 0.0f;
        Object J = ue7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = hk4.y(document.thumbs, 90, false, null, false);
                v5bVar.a = y2 != null ? y2.w : 100.0f;
                v5bVar.b = y2 != null ? y2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        v5bVar.a = documentAttribute.w;
                        v5bVar.b = documentAttribute.h;
                        return v5bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        v5bVar.a = documentAttribute2.w;
                        v5bVar.b = documentAttribute2.h;
                        return v5bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        v5bVar.a = documentAttribute3.w;
                        v5bVar.b = documentAttribute3.h;
                        return v5bVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (y = hk4.y(photo.sizes, an.b1(false), false, null, false)) != null) {
                    v5bVar.a = y.w;
                    v5bVar.b = y.h;
                }
            }
        }
        return v5bVar;
    }

    @Override // ap9
    public final int z() {
        ue7 ue7Var = this.Y.f;
        return (ue7Var.I() == null && ue7Var.Y == null) ? A() : A() - 1;
    }
}
