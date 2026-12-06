// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vy2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ xy2 b;

    public vy2(xy2 xy2Var, boolean z) {
        this.b = xy2Var;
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
        xy2 xy2Var = this.b;
        int i = xy2Var.d;
        byte b = xy2Var.Q;
        String str2 = null;
        if (b == 5 || b == 3) {
            TLRPC.Document document2 = xy2Var.M;
            if (document2 != null) {
                str2 = df4.s(null, document2);
                df4.H(i);
                file = df4.K(xy2Var.M);
            } else {
                if (xy2Var.K.content instanceof TLRPC.TL_webDocument) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(xy2Var.K.content.url));
                    sb.append(".");
                    sb.append(rr5.x(xy2Var.K.content.url, xy2Var.Q == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(df4.A(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (xy2Var.R) {
                TLRPC.BotInlineResult botInlineResult = xy2Var.K;
                if (botInlineResult != null) {
                    TLRPC.Document document3 = botInlineResult.document;
                    if (document3 instanceof TLRPC.TL_document) {
                        s = df4.s(null, document3);
                        df4.H(i);
                        K = df4.K(xy2Var.K.document);
                    } else {
                        TLRPC.Photo photo = botInlineResult.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            TLRPC.PhotoSize x = df4.x(photo.sizes, ul.Z0(false), true, null, false);
                            xy2Var.P = x;
                            s = df4.s(null, x);
                            df4.H(i);
                            K = df4.K(xy2Var.P);
                        } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(xy2Var.K.content.url));
                            sb2.append(".");
                            TLRPC.WebDocument webDocument = xy2Var.K.content;
                            sb2.append(rr5.x(webDocument.url, df4.I(webDocument.mime_type)));
                            s = sb2.toString();
                            K = new File(df4.A(4), s);
                            if (xy2Var.Q == 2) {
                                TLRPC.WebDocument webDocument2 = xy2Var.K.thumb;
                                if ((webDocument2 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument2.mime_type)) {
                                    s = null;
                                }
                            }
                        } else {
                            if (botInlineResult.thumb instanceof TLRPC.TL_webDocument) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(xy2Var.K.thumb.url));
                                sb3.append(".");
                                TLRPC.WebDocument webDocument3 = xy2Var.K.thumb;
                                sb3.append(rr5.x(webDocument3.url, df4.I(webDocument3.mime_type)));
                                s = sb3.toString();
                                K = new File(df4.A(4), s);
                            }
                            K = null;
                            s = null;
                        }
                    }
                    document = xy2Var.M;
                    if (document == null && xy2Var.Q == 2 && k97.K0(document) != null) {
                        file2 = K;
                        str = str2;
                    } else {
                        file2 = K;
                        str = s;
                    }
                } else {
                    TLRPC.Document document4 = xy2Var.M;
                    if (document4 != null) {
                        s = df4.s(null, document4);
                        df4.H(i);
                        K = df4.K(xy2Var.M);
                        document = xy2Var.M;
                        if (document == null) {
                        }
                        file2 = K;
                        str = s;
                    }
                    K = null;
                    s = null;
                    document = xy2Var.M;
                    if (document == null) {
                    }
                    file2 = K;
                    str = s;
                }
            }
            str = null;
            file2 = null;
        }
        ul.e3(new hb1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
