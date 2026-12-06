// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y33 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a43 b;
    public final /* synthetic */ g61 c;

    public /* synthetic */ y33(a43 a43Var, g61 g61Var, byte b) {
        this.a = b;
        this.b = a43Var;
        this.c = g61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final g61 g61Var = this.c;
        final a43 a43Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ul.e3(new Runnable() { // from class: x33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        g61 g61Var2 = g61Var;
                        a43 a43Var2 = a43Var;
                        switch (b3) {
                            case 0:
                                g61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                g61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                ul.e3(new Runnable() { // from class: x33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        g61 g61Var2 = g61Var;
                        a43 a43Var2 = a43Var;
                        switch (b32) {
                            case 0:
                                g61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
                                    break;
                                }
                                break;
                            default:
                                g61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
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
