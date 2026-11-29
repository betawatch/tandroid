// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zx2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ by2 b;

    public zx2(by2 by2Var, boolean z) {
        this.b = by2Var;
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
        String r;
        File I;
        TLRPC.Document document;
        by2 by2Var = this.b;
        int i = by2Var.d;
        byte b = by2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = by2Var.M;
            if (document2 != null) {
                str2 = ad4.r(null, document2);
                ad4.G(i);
                file = ad4.I(by2Var.M);
            } else {
                if (by2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(by2Var.K.content.url));
                    sb.append(".");
                    sb.append(dp5.x(by2Var.K.content.url, by2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(ad4.z(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (by2Var.R) {
                TLRPC.BotInlineResult botInlineResult = by2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        r = ad4.r(null, document3);
                        ad4.G(i);
                        I = ad4.I(by2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.Y0(false), true, null, false);
                            by2Var.P = w;
                            r = ad4.r(null, w);
                            ad4.G(i);
                            I = ad4.I(by2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(by2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = by2Var.K.content;
                            sb2.append(dp5.x(webDocument.url, ad4.H(webDocument.mime_type)));
                            r = sb2.toString();
                            I = new File(ad4.z(4), r);
                            if (by2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = by2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    r = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(by2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = by2Var.K.thumb;
                                sb3.append(dp5.x(webDocument3.url, ad4.H(webDocument3.mime_type)));
                                r = sb3.toString();
                                I = new File(ad4.z(4), r);
                            }
                            I = null;
                            r = null;
                        }
                    }
                    document = by2Var.M;
                    if (document == null && by2Var.Q == 2 && s67.J0(document) != null) {
                        file2 = I;
                        str = str2;
                    } else {
                        file2 = I;
                        str = r;
                    }
                } else {
                    TLRPC.Document document4 = by2Var.M;
                    if (document4 != null) {
                        r = ad4.r(null, document4);
                        ad4.G(i);
                        I = ad4.I(by2Var.M);
                        document = by2Var.M;
                        if (document == null) {
                        }
                        file2 = I;
                        str = r;
                    }
                    I = null;
                    r = null;
                    document = by2Var.M;
                    if (document == null) {
                    }
                    file2 = I;
                    str = r;
                }
            }
            str = null;
            file2 = null;
        }
        hm.c3(new db1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
