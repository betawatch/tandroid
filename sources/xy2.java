// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xy2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ zy2 b;

    public xy2(zy2 zy2Var, boolean z) {
        this.b = zy2Var;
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
        File K;
        TLRPC.Document document;
        zy2 zy2Var = this.b;
        int i = zy2Var.d;
        byte b = zy2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = zy2Var.M;
            if (document2 != null) {
                str2 = gf4.s(null, document2);
                gf4.H(i);
                file = gf4.K(zy2Var.M);
            } else {
                if (zy2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(zy2Var.K.content.url));
                    sb.append(".");
                    sb.append(us5.x(zy2Var.K.content.url, zy2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(gf4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (zy2Var.R) {
                TLRPC.BotInlineResult botInlineResult = zy2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = gf4.s(null, document3);
                        gf4.H(i);
                        K = gf4.K(zy2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = gf4.x(photo.sizes, am.a1(false), true, null, false);
                            zy2Var.P = x;
                            s = gf4.s(null, x);
                            gf4.H(i);
                            K = gf4.K(zy2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(zy2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = zy2Var.K.content;
                            sb2.append(us5.x(webDocument.url, gf4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            K = new File(gf4.A(4), s);
                            if (zy2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = zy2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(zy2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = zy2Var.K.thumb;
                                sb3.append(us5.x(webDocument3.url, gf4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                K = new File(gf4.A(4), s);
                            }
                            K = null;
                            s = null;
                        }
                    }
                    document = zy2Var.M;
                    if (document == null && zy2Var.Q == 2 && ca7.K0(document) != null) {
                        file2 = K;
                        str = str2;
                    } else {
                        file2 = K;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = zy2Var.M;
                    if (document4 != null) {
                        s = gf4.s(null, document4);
                        gf4.H(i);
                        K = gf4.K(zy2Var.M);
                        document = zy2Var.M;
                        if (document == null) {
                        }
                        file2 = K;
                        str = s;
                    }
                    K = null;
                    s = null;
                    document = zy2Var.M;
                    if (document == null) {
                    }
                    file2 = K;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        am.f3(new mb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
