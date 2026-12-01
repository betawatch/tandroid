// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xx2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ zx2 b;

    public xx2(zx2 zx2Var, boolean z) {
        this.b = zx2Var;
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00fa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        File file2;
        String str;
        String s;
        File J;
        TLRPC.Document document;
        zx2 zx2Var = this.b;
        int i = zx2Var.d;
        byte b = zx2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = zx2Var.M;
            if (document2 != null) {
                str2 = ud4.s(null, document2);
                ud4.H(i);
                file = ud4.J(zx2Var.M);
            } else {
                if (zx2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(zx2Var.K.content.url));
                    sb.append(".");
                    sb.append(hq5.x(zx2Var.K.content.url, zx2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(ud4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (zx2Var.R) {
                TLRPC.BotInlineResult botInlineResult = zx2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = ud4.s(null, document3);
                        ud4.H(i);
                        J = ud4.J(zx2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.Z0(false), true, null, false);
                            zx2Var.P = x;
                            s = ud4.s(null, x);
                            ud4.H(i);
                            J = ud4.J(zx2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(zx2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = zx2Var.K.content;
                            sb2.append(hq5.x(webDocument.url, ud4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            J = new File(ud4.A(4), s);
                            if (zx2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = zx2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(zx2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = zx2Var.K.thumb;
                                sb3.append(hq5.x(webDocument3.url, ud4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                J = new File(ud4.A(4), s);
                            }
                            J = null;
                            s = null;
                        }
                    }
                    document = zx2Var.M;
                    if (document == null && zx2Var.Q == 2 && z77.J0(document) != null) {
                        file2 = J;
                        str = str2;
                    } else {
                        file2 = J;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = zx2Var.M;
                    if (document4 != null) {
                        s = ud4.s(null, document4);
                        ud4.H(i);
                        J = ud4.J(zx2Var.M);
                        document = zx2Var.M;
                        if (document == null) {
                        }
                        file2 = J;
                        str = s;
                    }
                    J = null;
                    s = null;
                    document = zx2Var.M;
                    if (document == null) {
                    }
                    file2 = J;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        gl.d3(new pa1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
