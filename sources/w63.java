// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w63 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y63 b;
    public final /* synthetic */ f81 c;

    public /* synthetic */ w63(y63 y63Var, f81 f81Var, byte b) {
        this.a = b;
        this.b = y63Var;
        this.c = f81Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final f81 f81Var = this.c;
        final y63 y63Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: v63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        f81 f81Var2 = f81Var;
                        y63 y63Var2 = y63Var;
                        switch (b3) {
                            case 0:
                                f81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                f81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: v63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        f81 f81Var2 = f81Var;
                        y63 y63Var2 = y63Var;
                        switch (b32) {
                            case 0:
                                f81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                f81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
